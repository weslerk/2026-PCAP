/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v5.0 - Fliperama em Java, Aulas 33 e 34
 * Autor: Wesley
 * LIAC: O menu abre o cadastro, os jogos e a lista de partidas. Cada jogador
 * tem um apelido e um contador. O CSV guarda os dados entre execucoes.
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "Wesley";
    static final File ARQUIVO = new File("jogadores.csv");
    static final String[] JOGADAS = {"PEDRA", "PAPEL", "TESOURA"};
    static final Scanner teclado = new Scanner(System.in);
    static final Random sorteio = new Random();

    static void titulo(String mensagem) {
        System.out.println();
        System.out.println("=== " + mensagem + " ===");
    }

    static int lerNumero(String pergunta, int minimo, int maximo) {
        System.out.print(pergunta + ": ");
        while (teclado.hasNextLine()) {
            String texto = teclado.nextLine().trim();
            try {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException erro) {
                // A mesma mensagem vale para letras e numeros fora do intervalo.
            }
            System.out.print("Opcao invalida! Tente de novo: ");
        }
        return -1;
    }

    static String lerTexto(String pergunta) {
        System.out.print(pergunta + ": ");
        if (teclado.hasNextLine()) {
            return teclado.nextLine().trim();
        }
        return "";
    }

    static void mostrarMenu() {
        titulo("FLIPERAMA DO " + DONO);
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Excluir jogador");
        System.out.println("[5] Pedra, Papel e Tesoura");
        System.out.println("[0] Sair");
    }

    static void cadastrar(ArrayList<Jogador> cadastro) throws IOException {
        titulo("NOVO JOGADOR");
        String apelido = lerTexto("Apelido");
        if (apelido.isEmpty() || apelido.contains(",")) {
            System.out.println("Digite um apelido sem virgula.");
            return;
        }
        if (buscar(cadastro, apelido) != -1) {
            System.out.println("Esse apelido ja esta cadastrado.");
            return;
        }

        Jogador novo = new Jogador();
        novo.apelido = apelido;
        novo.partidas = 0;
        cadastro.add(novo);
        salvar(cadastro);
        System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void excluir(ArrayList<Jogador> cadastro) throws IOException {
        titulo("EXCLUIR JOGADOR");
        String apelido = lerTexto("Apelido");
        int posicao = buscar(cadastro, apelido);
        if (posicao == -1) {
            System.out.println("Apelido nao encontrado.");
            return;
        }

        Jogador jogador = cadastro.remove(posicao);
        salvar(cadastro);
        System.out.println("Jogador " + jogador.apelido + " excluido.");
    }

    static void listar(ArrayList<Jogador> cadastro) {
        titulo("JOGADORES CADASTRADOS");
        if (cadastro.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        }
        for (Jogador jogador : cadastro) {
            System.out.println(jogador.apelido + " | " + jogador.partidas + " partidas");
        }
    }

    static int buscar(ArrayList<Jogador> cadastro, String apelido) {
        for (int i = 0; i < cadastro.size(); i++) {
            Jogador jogador = cadastro.get(i);
            if (jogador.apelido.toLowerCase(Locale.ROOT).equals(apelido.toLowerCase(Locale.ROOT))) {
                return i;
            }
        }
        return -1;
    }

    static int escolherJogador(ArrayList<Jogador> cadastro) {
        String apelido = lerTexto("Quem vai jogar");
        int posicao = buscar(cadastro, apelido);
        if (posicao == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
        }
        return posicao;
    }

    static void registrarPartida(ArrayList<Jogador> cadastro, int posicao) throws IOException {
        Jogador jogador = cadastro.get(posicao);
        if (jogador.partidas < Integer.MAX_VALUE) {
            jogador.partidas++;
        }
        salvar(cadastro);
    }

    static void jogarAdivinhe(ArrayList<Jogador> cadastro) throws IOException {
        titulo("ADIVINHE O NUMERO");
        int posicao = escolherJogador(cadastro);
        if (posicao == -1) {
            return;
        }

        int segredo = sorteio.nextInt(100) + 1;
        System.out.println("Pensei num numero de 1 a 100.");
        int palpite = lerNumero("Seu palpite", 1, 100);
        int tentativas = 1;
        while (palpite != segredo) {
            if (palpite == -1) {
                return;
            }
            if (palpite < segredo) {
                System.out.println("Maior!");
            } else {
                System.out.println("Menor!");
            }
            palpite = lerNumero("Seu palpite", 1, 100);
            tentativas++;
        }
        registrarPartida(cadastro, posicao);
        Jogador jogador = cadastro.get(posicao);
        System.out.println("Acertou em " + tentativas + " tentativa(s), " + jogador.apelido + "!");
    }

    static String lerJogada() {
        String jogada = lerTexto("PEDRA, PAPEL ou TESOURA").toUpperCase(Locale.ROOT);
        while (!jogada.equals("PEDRA") && !jogada.equals("PAPEL") && !jogada.equals("TESOURA")) {
            if (!teclado.hasNextLine()) {
                return "";
            }
            System.out.println("Jogada invalida.");
            jogada = lerTexto("PEDRA, PAPEL ou TESOURA").toUpperCase(Locale.ROOT);
        }
        return jogada;
    }

    static void jogarPedraPapelTesoura(ArrayList<Jogador> cadastro) throws IOException {
        titulo("PEDRA, PAPEL E TESOURA");
        int posicao = escolherJogador(cadastro);
        if (posicao == -1) {
            return;
        }
        String jogada = lerJogada();
        if (jogada.isEmpty()) {
            return;
        }

        String computador = JOGADAS[sorteio.nextInt(JOGADAS.length)];
        boolean venceu = (jogada.equals("PEDRA") && computador.equals("TESOURA"))
                || (jogada.equals("PAPEL") && computador.equals("PEDRA"))
                || (jogada.equals("TESOURA") && computador.equals("PAPEL"));
        registrarPartida(cadastro, posicao);
        System.out.println("Computador: " + computador);
        if (jogada.equals(computador)) {
            System.out.println("Empate!");
        } else if (venceu) {
            System.out.println("Voce ganhou!");
        } else {
            System.out.println("Computador ganhou!");
        }
    }

    static ArrayList<Jogador> carregar() throws IOException {
        ArrayList<Jogador> cadastro = new ArrayList<Jogador>();
        if (Files.notExists(ARQUIVO.toPath())) {
            return cadastro;
        }

        try (Scanner arquivo = new Scanner(ARQUIVO, "UTF-8")) {
            while (arquivo.hasNextLine()) {
                String[] campos = arquivo.nextLine().split(",", -1);
                if (campos.length != 2) {
                    continue;
                }
                String apelido = campos[0].trim();
                if (apelido.isEmpty() || buscar(cadastro, apelido) != -1) {
                    continue;
                }
                try {
                    int partidas = Integer.parseInt(campos[1].trim());
                    if (partidas >= 0) {
                        Jogador jogador = new Jogador();
                        jogador.apelido = apelido;
                        jogador.partidas = partidas;
                        cadastro.add(jogador);
                    }
                } catch (NumberFormatException erro) {
                    // Uma linha incompleta nao impede a leitura das demais.
                }
            }
            if (arquivo.ioException() != null) {
                throw arquivo.ioException();
            }
        }
        return cadastro;
    }

    static void salvar(ArrayList<Jogador> cadastro) throws IOException {
        Path destino = ARQUIVO.toPath().toAbsolutePath();
        Path temporario = Files.createTempFile(destino.getParent(), "jogadores-", ".tmp");
        try {
            try (PrintWriter arquivo = new PrintWriter(temporario.toFile(), "UTF-8")) {
                for (Jogador jogador : cadastro) {
                    arquivo.println(jogador.apelido + "," + jogador.partidas);
                }
                if (arquivo.checkError()) {
                    throw new IOException("Nao foi possivel gravar o cadastro.");
                }
            }
            Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    public static void main(String[] args) throws IOException {
        ArrayList<Jogador> cadastro = carregar();
        mostrarMenu();
        int opcao = lerNumero("Sua escolha", 0, 5);
        while (opcao > 0) {
            if (opcao == 1) {
                jogarAdivinhe(cadastro);
            } else if (opcao == 2) {
                cadastrar(cadastro);
            } else if (opcao == 3) {
                listar(cadastro);
            } else if (opcao == 4) {
                excluir(cadastro);
            } else {
                jogarPedraPapelTesoura(cadastro);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 5);
        }
        salvar(cadastro);
        System.out.println("Ate a proxima!");
    }
}
