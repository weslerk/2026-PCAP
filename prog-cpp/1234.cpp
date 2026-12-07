// Beecrowd 1234 - Sentenca Dancante
// LIAC: Leio linhas inteiras e alterno a caixa a cada letra, mantendo os espacos.
#include <cctype>
#include <iostream>
#include <string>

int main() {
    std::string frase;
    while (std::getline(std::cin, frase)) {
        bool maiuscula = true;
        for (char& caractere : frase) {
            unsigned char letra = static_cast<unsigned char>(caractere);
            if (std::isalpha(letra)) {
                int convertida = maiuscula ? std::toupper(letra) : std::tolower(letra);
                caractere = static_cast<char>(convertida);
                maiuscula = !maiuscula;
            }
        }
        std::cout << frase << '\n';
    }
}
