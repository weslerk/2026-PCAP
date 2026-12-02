/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v4.0 - Fliperama em C++ (Aula 32)
 * Autor: Wesley
 * LIAC: O menu le uma opcao e usa dois vectors para guardar os jogadores.
 * Um vector tem os apelidos, e o outro tem as partidas na mesma ordem.
 * O Adivinhe e o Desafio da Tabuada contam partidas completas.
 * O ranking ordena os indices sem mudar o cadastro.
 * O CSV guarda um apelido e seu numero de partidas por linha.
 */
#include <algorithm>
#include <cstdlib>
#include <ctime>
#include <filesystem>
#include <fstream>
#include <iostream>
#include <limits>
#include <numeric>
#include <sstream>
#include <string>
#include <vector>
using namespace std;

#define DONO "Wesley"
#define ARQUIVO "jogadores.csv"

void linha() {
    cout << "========================================\n";
}

void titulo(const string &nome_tela) {
    linha();
    cout << "   " << nome_tela << '\n';
    linha();
}

int ler_numero(const string &pergunta, int menor, int maior) {
    cout << pergunta << ": ";
    string entrada;
    while (getline(cin, entrada)) {
        istringstream texto(entrada);
        int numero;
        char sobra;
        if (texto >> numero && !(texto >> sobra) &&
            numero >= menor && numero <= maior) {
            return numero;
        }
        cout << "Opcao invalida! Tente de novo: ";
    }
    return -1;
}

bool apelido_valido(const string &apelido) {
    return !apelido.empty() && apelido.find_first_of(" \t\r\n\v\f,") == string::npos;
}

bool ler_apelido(const string &pergunta, string &apelido) {
    cout << pergunta << ": ";
    if (!getline(cin, apelido)) {
        return false;
    }
    if (!apelido_valido(apelido)) {
        cout << "O apelido nao pode conter espacos ou virgula nem ficar vazio.\n";
        return false;
    }
    return true;
}

int buscar(const vector<string> &apelidos, const string &procurado) {
    int qtd = static_cast<int>(apelidos.size());
    for (int i = 0; i < qtd; i++) {
        if (apelidos[i] == procurado) {
            return i;
        }
    }
    return -1;
}

void cadastrar(vector<string> &apelidos, vector<int> &partidas) {
    titulo("NOVO JOGADOR");
    string novo;
    if (!ler_apelido("Apelido (sem espacos)", novo)) {
        return;
    }
    if (buscar(apelidos, novo) != -1) {
        cout << "Esse apelido ja esta cadastrado.\n";
        return;
    }
    apelidos.push_back(novo);
    partidas.push_back(0);
    cout << "Jogador " << novo << " cadastrado.\n";
}

void listar(const vector<string> &apelidos, const vector<int> &partidas) {
    titulo("JOGADORES CADASTRADOS");
    int qtd = static_cast<int>(apelidos.size());
    if (qtd == 0) {
        cout << "Nenhum jogador cadastrado ainda.\n";
    }
    for (int i = 0; i < qtd; i++) {
        cout << apelidos[i] << " | " << partidas[i] << " partidas\n";
    }
}

bool excluir(vector<string> &apelidos, vector<int> &partidas) {
    titulo("EXCLUIR JOGADOR");
    string apelido;
    if (!ler_apelido("Apelido a excluir", apelido)) {
        return false;
    }

    int posicao = buscar(apelidos, apelido);
    if (posicao == -1) {
        cout << "Jogador nao encontrado.\n";
        return false;
    }

    if (ler_numero("Excluir " + apelido + " (1 confirma, 0 cancela)", 0, 1) != 1) {
        cout << "Exclusao cancelada.\n";
        return false;
    }

    // Os elementos seguintes mudam de posicao nos dois vectors.
    apelidos.erase(apelidos.begin() + posicao);
    partidas.erase(partidas.begin() + posicao);
    cout << "Jogador " << apelido << " excluido.\n";
    return true;
}

bool alterar_apelido(vector<string> &apelidos) {
    titulo("ALTERAR APELIDO");
    string atual;
    if (!ler_apelido("Apelido atual", atual)) {
        return false;
    }

    int posicao = buscar(apelidos, atual);
    if (posicao == -1) {
        cout << "Jogador nao encontrado.\n";
        return false;
    }

    string novo;
    if (!ler_apelido("Novo apelido (sem espacos)", novo)) {
        return false;
    }
    if (novo == atual) {
        cout << "O apelido continua igual.\n";
        return false;
    }
    if (buscar(apelidos, novo) != -1) {
        cout << "Esse apelido ja esta cadastrado.\n";
        return false;
    }

    apelidos[posicao] = novo;
    cout << "Apelido alterado de " << atual << " para " << novo << ".\n";
    return true;
}

void mostrar_ranking(const vector<string> &apelidos, const vector<int> &partidas) {
    titulo("RANKING POR PARTIDAS");
    if (apelidos.empty()) {
        cout << "Nenhum jogador cadastrado ainda.\n";
        return;
    }

    // Ordena os indices pela contagem e conserva a ordem do cadastro nos empates.
    vector<size_t> ordem(apelidos.size());
    iota(ordem.begin(), ordem.end(), size_t{0});
    stable_sort(ordem.begin(), ordem.end(), [&partidas](size_t a, size_t b) {
        return partidas[a] > partidas[b];
    });

    for (size_t i = 0; i < ordem.size(); i++) {
        size_t posicao = ordem[i];
        cout << i + 1 << ". " << apelidos[posicao] << " | " << partidas[posicao] << " partidas\n";
    }
}

int escolher_jogador(const vector<string> &apelidos) {
    string jogador;
    if (!ler_apelido("Quem vai jogar", jogador)) {
        return -1;
    }
    int posicao = buscar(apelidos, jogador);
    if (posicao == -1) {
        cout << "Cadastre esse apelido antes de jogar.\n";
    }
    return posicao;
}

void contar_partida(vector<int> &partidas, int posicao) {
    if (partidas[posicao] < numeric_limits<int>::max()) {
        partidas[posicao]++;
    }
}

bool jogar_adivinhe(const vector<string> &apelidos, vector<int> &partidas) {
    titulo("ADIVINHE O NUMERO");
    int posicao = escolher_jogador(apelidos);
    if (posicao == -1) {
        return false;
    }

    int sorteado = rand() % 100 + 1;
    int tentativas = 0;
    cout << "Pensei num numero de 1 a 100.\n";
    while (true) {
        int palpite = ler_numero("Seu palpite", 1, 100);
        if (palpite == -1) {
            return false;
        }
        tentativas++;
        if (palpite == sorteado) {
            break;
        }
        cout << (palpite < sorteado ? "Maior!\n" : "Menor!\n");
    }
    contar_partida(partidas, posicao);
    cout << "Acertou em " << tentativas << " tentativas, " << apelidos[posicao] << "!\n";
    return true;
}

bool jogar_tabuada(const vector<string> &apelidos, vector<int> &partidas) {
    titulo("DESAFIO DA TABUADA");
    int posicao = escolher_jogador(apelidos);
    if (posicao == -1) {
        return false;
    }

    int pontos = 0;
    const int rodadas = 3;
    for (int rodada = 1; rodada <= rodadas; rodada++) {
        int primeiro = rand() % 10 + 1;
        int segundo = rand() % 10 + 1;
        int produto = primeiro * segundo;
        cout << "Rodada " << rodada << " de " << rodadas << '\n';
        int resposta = ler_numero("Quanto e " + to_string(primeiro) + " x " + to_string(segundo), 0, 100);
        if (resposta == -1) {
            return false;
        }
        if (resposta == produto) {
            pontos++;
            cout << "Acertou!\n";
        } else {
            cout << "Errou. A resposta era " << produto << ".\n";
        }
        linha();
    }

    contar_partida(partidas, posicao);
    cout << "Voce fez " << pontos << " ponto(s).\n";
    titulo(pontos >= 2 ? "VOCE VENCEU O DESAFIO!" : "TENTE NOVAMENTE!");
    return true;
}

bool salvar(const vector<string> &apelidos, const vector<int> &partidas) {
    const string temporario = string(ARQUIVO) + ".tmp";
    ofstream dados(temporario);
    if (!dados) {
        cerr << "Nao foi possivel abrir o arquivo para salvar o cadastro.\n";
        return false;
    }

    int qtd = static_cast<int>(apelidos.size());
    for (int i = 0; i < qtd; i++) {
        dados << apelidos[i] << ',' << partidas[i] << '\n';
    }
    dados.close();

    error_code erro;
    if (dados) {
        filesystem::rename(temporario, ARQUIVO, erro);
        if (!erro) {
            return true;
        }
    }
    filesystem::remove(temporario, erro);
    cerr << "Nao foi possivel salvar o cadastro.\n";
    return false;
}

bool carregar(vector<string> &apelidos, vector<int> &partidas) {
    ifstream dados(ARQUIVO);
    if (!dados) {
        error_code erro;
        if (!filesystem::exists(ARQUIVO, erro) && !erro) {
            return true;
        }
        cerr << "Nao foi possivel abrir o cadastro.\n";
        return false;
    }

    string registro;
    while (getline(dados, registro)) {
        istringstream linha_csv(registro);
        string apelido;
        int total_partidas;
        char sobra;
        if (getline(linha_csv, apelido, ',') && apelido_valido(apelido) &&
            linha_csv >> total_partidas && total_partidas >= 0 && !(linha_csv >> sobra) &&
            buscar(apelidos, apelido) == -1) {
            apelidos.push_back(apelido);
            partidas.push_back(total_partidas);
        }
    }
    if (!dados.eof() || dados.bad()) {
        cerr << "Nao foi possivel ler o cadastro completo.\n";
        return false;
    }
    return true;
}

void mostrar_menu() {
    titulo("FLIPERAMA DO " DONO);
    cout << "[1] Adivinhe o Numero\n";
    cout << "[2] Cadastrar jogador\n";
    cout << "[3] Listar jogadores\n";
    cout << "[4] Excluir jogador\n";
    cout << "[5] Desafio da Tabuada\n";
    cout << "[6] Alterar apelido\n";
    cout << "[7] Ranking por partidas\n";
    cout << "[0] Sair\n";
    linha();
}

int main() {
    srand(static_cast<unsigned int>(time(nullptr)));
    vector<string> apelidos;
    vector<int> partidas;
    if (!carregar(apelidos, partidas)) {
        return EXIT_FAILURE;
    }
    cout << "Jogadores carregados: " << apelidos.size() << '\n';
    while (true) {
        mostrar_menu();
        int escolha = ler_numero("Sua escolha", 0, 7);
        if (escolha <= 0) {
            break;
        }
        bool mudou = false;
        switch (escolha) {
            case 1:
                mudou = jogar_adivinhe(apelidos, partidas);
                break;
            case 2: {
                size_t quantidade_anterior = apelidos.size();
                cadastrar(apelidos, partidas);
                mudou = apelidos.size() != quantidade_anterior;
                break;
            }
            case 3:
                listar(apelidos, partidas);
                break;
            case 4:
                mudou = excluir(apelidos, partidas);
                break;
            case 5:
                mudou = jogar_tabuada(apelidos, partidas);
                break;
            case 6:
                mudou = alterar_apelido(apelidos);
                break;
            case 7:
                mostrar_ranking(apelidos, partidas);
                break;
        }
        if (mudou && !salvar(apelidos, partidas)) {
            return EXIT_FAILURE;
        }
    }
    if (!salvar(apelidos, partidas)) {
        return EXIT_FAILURE;
    }
    titulo("Ate a proxima!");
}
