package ifsc.edu.projetos.services;

import ifsc.edu.projetos.dtos.ProjetoRespostaDTO;
import org.bson.Document;
import org.bson.types.ObjectId;
import com.mongodb.client.gridfs.model.GridFSFile;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

@Service
public class ArmazenamentoArquivoService {

    private final GridFsTemplate gridFsTemplate;

    public ArmazenamentoArquivoService(GridFsTemplate gridFsTemplate) {
        this.gridFsTemplate = gridFsTemplate;
    }

    public ProjetoRespostaDTO salvarArquivo(MultipartFile arquivo) {
        if (arquivo == null || arquivo.isEmpty()) {
            throw new IllegalArgumentException("Arquivo não pode estar vazio");
        }

        try {
            byte[] cabecalho;
            try (InputStream entrada = arquivo.getInputStream()) {
                cabecalho = entrada.readNBytes(12);
            }
            // O tipo vem do conteúdo do arquivo, não do Content-Type declarado pelo cliente
            String tipo = tipoDaImagem(cabecalho);
            if (tipo == null) {
                throw new IllegalArgumentException(
                        "Formato de imagem não aceito. Envie PNG, JPEG, WEBP, GIF ou AVIF.");
            }

            String nomeOriginal = arquivo.getOriginalFilename();
            Document metadata = new Document();
            metadata.put("contentType", tipo);
            metadata.put("size", arquivo.getSize());

            ObjectId fileId = gridFsTemplate.store(
                    arquivo.getInputStream(),
                    nomeOriginal,
                    tipo,
                    metadata
            );

            return new ProjetoRespostaDTO(
                    fileId.toHexString(),
                    nomeOriginal,
                    fileId.toHexString(),
                    arquivo.getSize(),
                    "Arquivo salvo com sucesso"
            );
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar arquivo: " + e.getMessage(), e);
        }
    }

    // Reconhece pelos primeiros bytes os mesmos formatos aceitos pelo front-end; null se não for um deles
    static String tipoDaImagem(byte[] c) {
        if (comecaCom(c, 0, 0x89, 'P', 'N', 'G')) return "image/png";
        if (comecaCom(c, 0, 0xFF, 0xD8, 0xFF)) return "image/jpeg";
        if (comecaCom(c, 0, 'G', 'I', 'F', '8')) return "image/gif";
        if (comecaCom(c, 0, 'R', 'I', 'F', 'F') && comecaCom(c, 8, 'W', 'E', 'B', 'P')) return "image/webp";
        if (comecaCom(c, 4, 'f', 't', 'y', 'p', 'a', 'v', 'i')) return "image/avif"; // marcas avif e avis
        return null;
    }

    private static boolean comecaCom(byte[] conteudo, int posicao, int... esperado) {
        if (conteudo.length < posicao + esperado.length) {
            return false;
        }
        for (int i = 0; i < esperado.length; i++) {
            if ((conteudo[posicao + i] & 0xFF) != esperado[i]) {
                return false;
            }
        }
        return true;
    }

    public void removerArquivo(String id) {
        gridFsTemplate.delete(Query.query(Criteria.where("_id").is(new ObjectId(id))));
    }

    // Busca um arquivo salvo pelo id devolvido no upload; vazio se o id for inválido ou não existir
    public Optional<GridFsResource> buscarArquivo(String id) {
        if (id == null || !ObjectId.isValid(id)) {
            return Optional.empty();
        }

        GridFSFile arquivo = gridFsTemplate.findOne(
                Query.query(Criteria.where("_id").is(new ObjectId(id))));

        if (arquivo == null) {
            return Optional.empty();
        }
        return Optional.of(gridFsTemplate.getResource(arquivo));
    }
}
