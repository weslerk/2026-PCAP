// Beecrowd 2059 - Impar, Par ou Roubo
// LIAC: Resolvo roubo e acusacao antes de verificar a paridade da soma.
#include <iostream>

int main() {
    bool escolheu_par;
    int numero_um, numero_dois;
    bool roubou, acusou;
    if (!(std::cin >> escolheu_par >> numero_um >> numero_dois >> roubou >> acusou)) {
        return 0;
    }

    bool primeiro_venceu;
    if (roubou || acusou) {
        primeiro_venceu = !(roubou && acusou);
    } else {
        bool soma_par = (numero_um + numero_dois) % 2 == 0;
        primeiro_venceu = escolheu_par == soma_par;
    }
    std::cout << "Jogador " << (primeiro_venceu ? 1 : 2) << " ganha!\n";
}
