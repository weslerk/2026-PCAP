# Fliperama em C++

Wesley · MeuApp v4.0 · Aula 32

## O que é

O fliperama tem o Adivinhe o Número e o Desafio da Tabuada. Na Tabuada são três multiplicações e dois acertos dão a vitória. O ranking conta as partidas concluídas. [Versão original da Tabuada em Python](../fliperama/meujogo.py)

## Como rodar

```bash
cd fliperama-cpp
g++ -std=c++17 -Wall -Wextra fliperama.cpp -o fliperama
./fliperama
```

Use 1 ou 5 para jogar, 2 para cadastrar, 3 para listar, 4 para excluir, 6 para editar, 7 para ver o ranking e 0 para sair. O apelido precisa ser único, sem espaços nem vírgulas.

Exemplo de ranking após uma partida de teste da Tabuada.

```text
RANKING POR PARTIDAS
1. Lia | 1 partidas
```

## Arquivos

- [fliperama.cpp](fliperama.cpp) tem o menu, o cadastro e os jogos.
- [jogadores.csv](jogadores.csv) guarda o apelido e o total de partidas. O programa carrega o cadastro ao abrir e salva depois de cada alteração ou partida concluída.

## Comparação entre C e C++

| Operação | [C](../fliperama-c/fliperama.c) | [C++](fliperama.cpp) |
|---|---|---|
| Ler números | `scanf` lê um inteiro. | `getline` lê a linha e `istringstream` valida a entrada. |
| Guardar apelidos | `strcpy` copia o texto para um vetor de `char`. | `push_back` guarda a `string`. |
| Buscar jogador | `strcmp` compara os apelidos. | `==` compara as `strings`. |
| Atualizar o cadastro | `cadastrar` devolve o novo total. | `cadastrar` altera os dois `vectors` por referência. |
| Controlar o tamanho | `CAPACIDADE` limita o cadastro a 50. | `size()` indica o tamanho atual do `vector`. |
| Gravar o CSV | `fopen` e `fprintf` gravam os dados. | `ofstream` grava em um arquivo temporário antes da troca. |

## O que o C++ decidiu por mim

O `vector` aumenta o espaço quando entra um jogador, e a `string` cuida do tamanho do apelido. Os dois vetores usam a mesma posição para o apelido e a contagem. Na exclusão, `erase` tira essa posição dos dois. O ranking ordena só as posições, então a lista de cadastro mantém a ordem original.

## Autoavaliação

Conceito esperado **B**. Meta **A**.

1. **Estrutura e Git (B).** Cabeçalho LIAC, menu com o nome do dono e executáveis no `.gitignore`.
2. **Cadastro (B).** Dois vetores por referência, edição de apelidos, exclusão confirmada e ranking.
3. **Jogos (B).** Adivinhe e Tabuada contam a partida ao terminar.
4. **Persistência (B).** O CSV carrega ao abrir e é atualizado após alterações e partidas.
5. **Documentação (B).** Comando para rodar e seis comparações entre C e C++.
