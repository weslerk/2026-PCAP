// Beecrowd 2137 - A Biblioteca do Senhor Severino
// LIAC: Guardo os codigos como texto, ordeno cada lote e preservo os zeros a esquerda.
#include <algorithm>
#include <iostream>
#include <string>
#include <vector>

int main() {
    int quantidade;
    while (std::cin >> quantidade && quantidade > 0) {
        std::vector<std::string> codigos(quantidade);
        for (std::string& codigo : codigos) {
            if (!(std::cin >> codigo)) {
                return 0;
            }
        }

        std::sort(codigos.begin(), codigos.end());
        for (const std::string& codigo : codigos) {
            std::cout << codigo << '\n';
        }
    }
}
