# Fliperama em C++

Wesley · 2026-PCAP · MeuApp v4.0 · Aula 32

## O que faz

O Adivinhe sorteia um número de 1 a 100. No [Desafio da Tabuada](../fliperama/meujogo.py), dois acertos em três rodadas dão a vitória. O ranking usa as partidas concluídas.

## Como rodar

```bash
cd fliperama-cpp
g++ -std=c++17 -Wall -Wextra fliperama.cpp -o fliperama
./fliperama
```

`1` e `5` abrem os jogos, `2` cadastra, `3` lista, `4` exclui, `6` renomeia, `7` exibe o ranking e `0` sai. Use apelidos únicos, sem espaços nem vírgulas.

## Arquivos

- [fliperama.cpp](fliperama.cpp) contém o menu, o cadastro e os jogos.
- [jogadores.csv](jogadores.csv) guarda o apelido e a contagem de partidas. É lido ao abrir e salvo após cada mudança.

## C × C++

| Operação | [C](../fliperama-c/fliperama.c) | [C++](fliperama.cpp) |
|---|---|---|
| Ler números | `scanf` (46). | `getline` e `istringstream` (40–41). |
| Guardar apelidos | `strcpy` (99). | `push_back` (89–90). |
| Buscar jogador | `strcmp(...) == 0` (76). | `==` (72). |
| Atualizar cadastro | Retorno com o novo `total` (102). | `void cadastrar` recebe referências (79). |
| Controlar capacidade | `CAPACIDADE` limita a 50 (20, 86). | O vetor cresce com `push_back` e informa o tamanho por `size()` (89–90, 96). |
| Abrir e gravar CSV | `fopen` (169, 202). | `ifstream` e `ofstream` (285, 260). |

## O que o C++ decidiu por mim

`vector` gerencia o espaço e `string` gerencia o texto. `erase` remove a mesma posição nos dois vetores.
`cadastrar` altera os vetores originais por referência. Como o tamanho está em `size()`, a função pode retornar `void`.

## Autoavaliação

Conceito desejado **B**.

| Critério | Evidência |
|---|---|
| Estrutura e Git | Cabeçalho LIAC, menu com autor e executáveis no `.gitignore`. |
| Cadastro | Vetores por referência, edição de apelidos, exclusão confirmada e ranking. |
| Jogos | Adivinhe e Tabuada contam a partida ao terminar. |
| Arquivo | O CSV é carregado ao abrir e salvo após alterações e partidas. |
| README | Comando para executar, seis comparações e explicação dos vetores. |

Foi usada IA para revisar esta documentação e conferir o programa com testes locais.
