package ifsc.edu.projetos.services;

import ifsc.edu.projetos.dtos.ProjetoRespostaDTO;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArmazenamentoArquivoServiceTest {

    @Mock
    private GridFsTemplate gridFsTemplate;

    @InjectMocks
    private ArmazenamentoArquivoService armazenamento;

    // Assinatura de PNG seguida de um conteúdo qualquer
    private static final byte[] PNG = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 1, 2, 3};

    @Test
    void salvaConteudoMetadadosERetornaRespostaOriginal() throws Exception {
        byte[] conteudo = PNG;
        MockMultipartFile arquivo = new MockMultipartFile(
                "arquivo", "imagem.png", "image/png", conteudo);
        ObjectId id = new ObjectId();
        when(gridFsTemplate.store(any(InputStream.class), eq("imagem.png"),
                eq("image/png"), any(Document.class))).thenReturn(id);

        ProjetoRespostaDTO resposta = armazenamento.salvarArquivo(arquivo);

        assertEquals(id.toHexString(), resposta.getId());
        assertEquals(id.toHexString(), resposta.getCaminhoArmazenado());
        assertEquals("imagem.png", resposta.getNomeOriginal());
        assertEquals(conteudo.length, resposta.getTamanhoBytes());
        assertEquals("Arquivo salvo com sucesso", resposta.getMensagem());

        ArgumentCaptor<InputStream> stream = ArgumentCaptor.forClass(InputStream.class);
        ArgumentCaptor<Document> metadata = ArgumentCaptor.forClass(Document.class);
        verify(gridFsTemplate).store(stream.capture(), eq("imagem.png"),
                eq("image/png"), metadata.capture());
        assertArrayEquals(conteudo, stream.getValue().readAllBytes());
        assertEquals("image/png", metadata.getValue().getString("contentType"));
        assertEquals((long) conteudo.length, metadata.getValue().getLong("size"));
    }

    @Test
    void rejeitaArquivoVazioSemGravar() {
        MockMultipartFile arquivo = new MockMultipartFile("arquivo", new byte[0]);

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> armazenamento.salvarArquivo(arquivo));

        assertEquals("Arquivo não pode estar vazio", erro.getMessage());
        verifyNoInteractions(gridFsTemplate);
    }

    @Test
    void rejeitaArquivoQueNaoEImagemMesmoComTipoDeclaradoDeImagem() {
        MockMultipartFile arquivo = new MockMultipartFile("arquivo", "imagem.png", "image/png",
                "<script>alert(1)</script>".getBytes(StandardCharsets.UTF_8));

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> armazenamento.salvarArquivo(arquivo));

        assertEquals("Formato de imagem não aceito. Envie PNG, JPEG, WEBP, GIF ou AVIF.", erro.getMessage());
        verifyNoInteractions(gridFsTemplate);
    }

    @Test
    void reconheceOsFormatosAceitosPeloConteudo() {
        assertEquals("image/png", ArmazenamentoArquivoService.tipoDaImagem(PNG));
        assertEquals("image/jpeg", ArmazenamentoArquivoService.tipoDaImagem(new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, 0}));
        assertEquals("image/gif", ArmazenamentoArquivoService.tipoDaImagem("GIF89a".getBytes(StandardCharsets.US_ASCII)));
        assertEquals("image/webp", ArmazenamentoArquivoService.tipoDaImagem("RIFF\0\0\0\0WEBP".getBytes(StandardCharsets.US_ASCII)));
        assertEquals("image/avif", ArmazenamentoArquivoService.tipoDaImagem("\0\0\0\034ftypavif".getBytes(StandardCharsets.US_ASCII)));
        assertNull(ArmazenamentoArquivoService.tipoDaImagem("<svg></svg>".getBytes(StandardCharsets.US_ASCII)));
        assertNull(ArmazenamentoArquivoService.tipoDaImagem(new byte[]{(byte) 0x89}));
    }

    @Test
    void rejeitaArquivoNuloSemGravar() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> armazenamento.salvarArquivo(null));

        assertEquals("Arquivo não pode estar vazio", erro.getMessage());
        verifyNoInteractions(gridFsTemplate);
    }

    @Test
    void mantemMensagemECausaDaFalhaDeLeitura() throws Exception {
        MultipartFile arquivo = mock(MultipartFile.class);
        IOException falha = new IOException("leitura interrompida");
        when(arquivo.getInputStream()).thenThrow(falha);

        RuntimeException erro = assertThrows(RuntimeException.class,
                () -> armazenamento.salvarArquivo(arquivo));

        assertEquals("Erro ao salvar arquivo: leitura interrompida", erro.getMessage());
        assertSame(falha, erro.getCause());
        verifyNoInteractions(gridFsTemplate);
    }

    @Test
    void propagaFalhaDoBancoSemAlterarAExcecao() {
        MockMultipartFile arquivo = new MockMultipartFile(
                "arquivo", "imagem.png", "image/png", PNG);
        DataAccessResourceFailureException falha =
                new DataAccessResourceFailureException("armazenamento indisponível");
        when(gridFsTemplate.store(any(InputStream.class), anyString(),
                anyString(), any(Document.class))).thenThrow(falha);

        assertSame(falha, assertThrows(DataAccessResourceFailureException.class,
                () -> armazenamento.salvarArquivo(arquivo)));
    }
}
