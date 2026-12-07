# Fliperama em Python

Wesley — PCAP 2026.

## O que ele faz

Adivinhe o Número, Pedra-Papel-Tesoura, Par ou Ímpar e Desafio da Tabuada. O cadastro permite incluir, listar, alterar e excluir jogadores. O Top 10 mostra quem mais jogou.

## Como rodar

```bash
cd fliperama
python3 main.py
```

Escolha o jogo no menu. Use `5` para abrir o cadastro e `0` para salvar e sair.

## Os arquivos

- `main.py` liga o menu aos quatro jogos. `telas.py` cuida da apresentação.
- `modulos.py` concentra a validação. Assim, `ler_texto` serve ao cadastro e à edição sem duplicar código.
- `placar.py` e `jogadores.py` leem e gravam `placar.csv` e `jogadores.csv`.
- [Desafio da Tabuada](README-meujogo.md) explica a regra e as peças reaproveitadas.

## As aulas

Aulas 20–23: jogos em módulos, placar em arquivo, cadastro e documentação.

## Exemplo e limites

```text
[4] Desafio da Tabuada
[5] Jogadores
[0] Sair
Sua escolha: 4
Quem vai jogar (apelido): wesley
```

Use nomes de exibição sem vírgula. As partidas terminadas contam para o placar. Um apelido ausente joga sem alterar o cadastro.

## Autoavaliação

Conceito esperado nesta versão: B.

| Critério | Conceito | Onde está |
|---|---|---|
| 1. Estrutura | B | Cabeçalho e funções em `jogadores.py`. |
| 2. Cadastro | B | Funções `cadastrar`, `listar`, `alterar` e `excluir` em `jogadores.py`. |
| 3. Busca | B | `buscar` em `jogadores.py` e a checagem de `-1` em `main.py`. |
| 4. Arquivo | B | `salvar_jogadores` e `carregar_jogadores` em `jogadores.py`. O CSV tem três cadastros feitos pelo menu. |
| 5. README | B | As seis seções deste arquivo e o exemplo acima. |
| 6. Meu jogo | B | `meujogo.py` e `README-meujogo.md`. |

Foi usada IA para ajustar a validação do cadastro, a contagem de partidas e esta documentação.
