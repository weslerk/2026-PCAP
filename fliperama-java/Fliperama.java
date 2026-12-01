/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v5.0 - Fliperama em Java, Aula 33
 * Autor: Wesley
 * LIAC: O menu aceita de 0 a 3. Cada jogador tem um apelido e um contador
 * de partidas. O contador aumenta quando o jogador acerta o numero.
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "Wesley";
    static Scanner teclado = new Scanner(System.in);
    static Random sorteio = new Random();

    static void titulo(String mensagem) {
        System.out.println();
        System.out.println("=== " + mensagem + " ===");
    }

    static int lerInteiro() {
        int numero = -1;
        if (teclado.hasNextInt()) {
            numero = teclado.nextInt();
        }
        if (teclado.hasNextLine()) {
            teclado.nextLine();
        }
        return numero;
    }

    static int lerNumero(String pergunta, int minimo, int maximo) {
        System.out.print(pergunta + ": ");
        while (teclado.hasNextLine()) {
            int numero = lerInteiro();
            if (numero >= minimo && numero <= maximo) {
                return numero;
            }
            System.out.print("Opcao invalida! Tente de novo: ");
        }
        return -1;
    }

    static String lerTexto(String pergunta) {
        System.out.print(pergunta + ": ");
        if (teclado.hasNextLine()) {
            return teclado.nextLine();
        }
        return "";
    }

    static void mostrarMenu() {
        titulo("FLIPERAMA DO " + DONO);
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[0] Sair");
    }

    static void cadastrar(ArrayList<Jogador> cadastro) {
        titulo("NOVO JOGADOR");
        Jogador novo = new Jogador();
        novo.apelido = lerTexto("Apelido");
        if (novo.apelido.equals("")) {
            System.out.println("Digite um apelido.");
            return;
        }
        novo.partidas = 0;
        cadastro.add(novo);
        System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void listar(ArrayList<Jogador> cadastro) {
        titulo("JOGADORES CADASTRADOS");
        if (cadastro.size() == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        }
        for (int i = 0; i < cadastro.size(); i++) {
            Jogador jogador = cadastro.get(i);
            System.out.println(jogador.apelido + " | " + jogador.partidas + " partidas");
        }
    }

    static int buscar(ArrayList<Jogador> cadastro, String apelido) {
        for (int i = 0; i < cadastro.size(); i++) {
            Jogador jogador = cadastro.get(i);
            if (jogador.apelido.equals(apelido)) {
                return i;
            }
        }
        return -1;
    }

    static void jogarAdivinhe(ArrayList<Jogador> cadastro) {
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
        System.out.println("Acertou em " + tentativas + " tentativa(s), " + apelido + "!");
    }

    public static void main(String[] args) {
        ArrayList<Jogador> cadastro = new ArrayList<Jogador>();
        mostrarMenu();
        int opcao = lerNumero("Sua escolha", 0, 3);
        while (opcao > 0) {
            if (opcao == 1) {
                jogarAdivinhe(cadastro);
            } else if (opcao == 2) {
                cadastrar(cadastro);
            } else {
                listar(cadastro);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 3);
        }
        System.out.println("Ate a proxima!");
    }
}
