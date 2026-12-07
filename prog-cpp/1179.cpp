// Beecrowd 1179 - Preenchimento de Vetor IV
// LIAC: Separo pares e impares em grupos de cinco e mostro as sobras no fim.
#include <iostream>
#include <vector>

void mostrar(const char* nome, const std::vector<int>& grupo) {
    for (std::size_t i = 0; i < grupo.size(); ++i) {
        std::cout << nome << '[' << i << "] = " << grupo[i] << '\n';
    }
}

int main() {
    const int total = 15;
    const std::size_t tamanho_grupo = 5;
    std::vector<int> pares;
    std::vector<int> impares;

    for (int i = 0; i < total; ++i) {
        int numero;
        if (!(std::cin >> numero)) {
            return 0;
        }

        bool eh_par = numero % 2 == 0;
        std::vector<int>& grupo = eh_par ? pares : impares;
        grupo.push_back(numero);
        if (grupo.size() == tamanho_grupo) {
            mostrar(eh_par ? "par" : "impar", grupo);
            grupo.clear();
        }
    }
    mostrar("impar", impares);
    mostrar("par", pares);
}
