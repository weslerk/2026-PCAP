# Desafio da Tabuada

Wesley — meu jogo do Fliperama. É a opção 4 do menu.

## Regra

São três multiplicações com números sorteados de 1 a 10.
Cada acerto vale um ponto. Para ganhar, precisa acertar pelo menos duas.

## Como jogar

```bash
cd fliperama
python3 main.py
```

Escolha 4, digite seu apelido e responda às contas.

## O que foi reaproveitado

| Peça | Módulo | Onde | Para quê |
|---|---|---|---|
| `titulo()` | `telas.py` | `meujogo.py:17,47–49` | Título e resultado. |
| `linha()` | `telas.py` | `meujogo.py:42` | Separar rodadas. |
| `ler_numero()` | `modulos.py` | `meujogo.py:26–30` | Validar a resposta de 0 a 100. |
| `salvar_placar()` | `placar.py` | `main.py:65` | Gravar o placar ao sair. |
| `buscar()` | `jogadores.py` | `main.py:75` | Identificar o jogador antes da partida. |

## Exemplo

```text
Rodada 1 de 3
Quanto e 4 x 6: 24
Acertou!
```

## O que falta

Ainda não tem níveis de dificuldade. As contas são sempre de 1 a 10.
