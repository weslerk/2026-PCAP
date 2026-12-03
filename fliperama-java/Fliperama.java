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
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "Wesley";
    static final File ARQUIVO = new File("jogadores.csv");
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
            if (jogador.apelido.equalsIgnoreCase(apelido)) {
                return i;
            }
        }
        return -1;
    }

    static void jogarAdivinhe(ArrayList<Jogador> cadastro) throws IOException {
        titulo("ADIVINHE O NUMERO");
        String apelido = lerTexto("Quem vai jogar");
        int posicao = buscar(cadastro, apelido);
        if (posicao == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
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
        Jogador jogador = cadastro.get(posicao);
        jogador.partidas++;
        salvar(cadastro);
        System.out.println("Acertou em " + tentativas + " tentativa(s), " + jogador.apelido + "!");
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
        int opcao = lerNumero("Sua escolha", 0, 4);
        while (opcao > 0) {
            if (opcao == 1) {
                jogarAdivinhe(cadastro);
            } else if (opcao == 2) {
                cadastrar(cadastro);
            } else if (opcao == 3) {
                listar(cadastro);
            } else {
                excluir(cadastro);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 4);
        }
        salvar(cadastro);
        System.out.println("Ate a proxima!");
    }
}
