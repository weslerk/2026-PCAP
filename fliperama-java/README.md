# Fliperama em Java

MeuApp v5.0 · 2026-PCAP · Aulas 33 e 34

## O que faz

Cadastra, lista e exclui jogadores. O Adivinhe o Número e o Pedra, Papel e Tesoura contam uma partida ao terminar. Para jogar, informe um apelido cadastrado.

## Como rodar

```text
cd fliperama-java
javac Fliperama.java
java Fliperama
```

Use `1` ou `5` para jogar, `2` para cadastrar, `3` para listar, `4` para excluir e `0` para sair.

## Arquivos

- `Fliperama.java` tem o menu, o cadastro e os jogos.
- `jogadores.csv` guarda `apelido,partidas`. Sem o arquivo, o cadastro começa vazio. O programa grava após cadastro, exclusão, partida concluída e saída.

## Comparação entre C++ e Java

| Operação | C++ | Java |
| --- | --- | --- |
| Passar o cadastro | `vector<string> &apelidos` (`fliperama.cpp:79`) | `ArrayList<Jogador> cadastro` (`Fliperama.java:71`) |
| Adicionar jogador | `push_back` nos dois vetores (`fliperama.cpp:89–90`) | `cadastro.add(novo)` (`Fliperama.java:86`) |
| Buscar apelido | `apelidos[i] == procurado` (`fliperama.cpp:72`) | `equals` após normalizar (`Fliperama.java:118`) |
| Arquivo ausente | `filesystem::exists` (`fliperama.cpp:288`) | `Files.notExists` (`Fliperama.java:210`) |
| Ler o CSV | `getline(dados, registro)` (`fliperama.cpp:296`) | `nextLine().split(",", -1)` (`Fliperama.java:216`) |
| Gravar o CSV | `ofstream` (`fliperama.cpp:260`) | `PrintWriter` (`Fliperama.java:247`) |

## O que o Java decidiu por mim

O `ArrayList` cresce conforme entram jogadores. Cada `Jogador` reúne apelido e total de partidas. O Java passa a referência à lista por valor e os métodos alteram a mesma lista.

`IOException` sinaliza falhas na leitura ou na gravação do cadastro.
`throws IOException` declara que o método pode repassar essa falha a quem o chamou.

## Autoavaliação

Conceito pretendido **B**.

- Estrutura: menu e métodos em `Fliperama.java`, entrada na linha 261.
- Cadastro: validação, exclusão e busca nas linhas 71–123.
- Jogos: Adivinhe e Pedra, Papel e Tesoura nas linhas 142–198.
- Persistência: gravação na linha 243, leitura na 208 e três cadastros no CSV.
- Comparação: seis operações na tabela e a explicação de `IOException` acima.

Foi usada IA para ajudar a escrever e implementar parte do código, testar o programa e revisar este README.
