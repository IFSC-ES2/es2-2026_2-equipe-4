#!/usr/bin/env python3
"""Mede o NCLOC (M-01) do codigo de producao em um commit: python scripts/medir_ncloc.py <ref>."""
import re
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
# Mesmo escopo da ficha M-01: sem testes, configuracoes, dependencias e arquivos gerados.
GRUPOS = {
    "Backend (Java)": re.compile(r"^src/backend/[^/]+/src/main/java/.*\.java$"),
    "Frontend (JS/JSX)": re.compile(r"^src/frontend/src/.*\.jsx?$"),
    "Frontend (CSS/HTML)": re.compile(r"^src/frontend/(src/.*\.css|index\.html)$"),
}
TESTE = re.compile(r"\.test\.|/test/|setupTests|Teste\.jsx?$")
BLOCO = {"html": ("<!--", "-->")}


def git(*args):
    return subprocess.check_output(["git", *args], cwd=ROOT, encoding="utf-8")


def contar(texto, extensao):
    """Retorna (linhas totais, linhas de comentario, linhas em branco)."""
    inicio, fim = BLOCO.get(extensao, ("/*", "*/"))
    linhas = texto.replace("\r", "").split("\n")
    if linhas and linhas[-1] == "":
        linhas.pop()
    comentario = branco = 0
    em_bloco = False
    for linha in linhas:
        s = linha.strip()
        if em_bloco:
            comentario += 1
            em_bloco = fim not in s
        elif not s:
            branco += 1
        elif s.startswith(inicio):
            comentario += 1
            em_bloco = fim not in s[len(inicio):]
        elif extensao != "html" and (s.startswith("//") or s.startswith("{/*") and s.endswith("*/}")):
            comentario += 1
    return len(linhas), comentario, branco


def medir(ref):
    arquivos = git("ls-tree", "-r", "--name-only", ref, "--", "src").splitlines()
    resultado = {}
    for nome, padrao in GRUPOS.items():
        n = total = com = bra = 0
        for caminho in arquivos:
            if padrao.match(caminho) and not TESTE.search(caminho):
                t, c, b = contar(git("show", f"{ref}:{caminho}"), caminho.rsplit(".", 1)[1])
                n, total, com, bra = n + 1, total + t, com + c, bra + b
        resultado[nome] = (n, total, com, bra, total - com - bra)
    return resultado


def autoteste():
    assert contar("a\n\n// x\n/* y\n z */\nb\n", "java") == (6, 3, 1)
    assert contar("<p>\n<!-- x\n-->\n", "html") == (3, 2, 0)
    assert contar("{/* x */}\nconst a = 1 // fim\n", "jsx") == (2, 1, 0)


if __name__ == "__main__":
    autoteste()
    ref = sys.argv[1] if len(sys.argv) > 1 else "HEAD"
    soma = [0] * 5
    print(f"Commit: {git('rev-parse', '--short', ref).strip()}")
    print("| Codigo | Arquivos | Linhas totais | Comentario | Em branco | NCLOC |")
    print("|---|---:|---:|---:|---:|---:|")
    for nome, valores in medir(ref).items():
        soma = [a + b for a, b in zip(soma, valores)]
        print(f"| {nome} | " + " | ".join(map(str, valores)) + " |")
    print("| **Total** | " + " | ".join(f"**{v}**" for v in soma) + " |")
