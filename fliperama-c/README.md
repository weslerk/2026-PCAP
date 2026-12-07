# Fliperama em C

Wesley · 2026-PCAP · MeuApp v3.0 · Aulas 28 e 29

## O que faz

O Adivinhe sorteia um número de 1 a 100, dá dicas e mostra quantas tentativas foram usadas. É preciso cadastrar um apelido para jogar.

## Como rodar

```bash
cd fliperama-c
gcc -std=c11 -Wall -Wextra fliperama.c -o fliperama
./fliperama
```

`1` joga, `2` cadastra, `3` lista, `4` exclui e `0` sai. Use apelidos únicos com até 19 caracteres, sem espaços nem vírgulas.

## Arquivos

- [fliperama.c](fliperama.c) contém o menu, o cadastro e o jogo.
- [jogadores.csv](jogadores.csv) guarda um apelido e sua contagem por linha. O jogo carrega o cadastro ao abrir e grava após cadastro, exclusão ou partida concluída.

## Python × C

| Operação | [Python](../fliperama/jogadores.py) | [C](fliperama.c) |
|---|---|---|
| Guardar jogador | `append` (39). | `strcpy` e contagem zero (99–100). |
| Comparar apelidos | `==` (85). | `strcmp(...) == 0` (76). |
| Saber a quantidade | `len(jogadores)` (49). | `total` e `CAPACIDADE` (86). |
| Excluir ficha | `pop(i)` (126). | Deslocamento nos dois vetores (130–135). |
| Começar sem CSV | `exists` (148). | `fopen` e teste de `NULL` (202–210). |
| Gravar CSV | `open` e `write` (136–141). | `fopen` e `fprintf` no temporário (169–176). |

## O que o C me obrigou a decidir

`nomes` e `jogos` têm 50 posições fixas. A mesma posição liga um apelido à contagem de partidas.
Os parâmetros de vetor apontam para os dados originais, então a função pode alterá-los no lugar. `total`, um inteiro passado por valor, é uma cópia. A função devolve a nova quantidade.

## Autoavaliação

Conceito desejado **B**.

| Critério | Evidência |
|---|---|
| Estrutura e Git | Cabeçalho LIAC, menu com autor e executáveis no `.gitignore`. |
| Cadastro | `buscar` recusa apelidos repetidos, e `excluir` atualiza os dois vetores. |
| Jogo | `jogar_adivinhe` conta a partida após o acerto e mostra as tentativas. |
| Arquivo | `carregar` recupera o cadastro. `salvar` grava após cada alteração. |
| README | Comando para executar, seis comparações e explicação da capacidade. |

Foi usada IA para ajustar a exclusão, a contagem de partidas, a gravação do CSV e esta documentação.
