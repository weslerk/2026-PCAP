// Beecrowd 1176 - Fibonacci em Vetor
// LIAC: Calculo uma vez os termos de 0 a 60 e consulto o vetor.
#include <iostream>
#include <vector>

int main() {
    const int ultimo_indice = 60;
    std::vector<long long> fibonacci(ultimo_indice + 1);
    fibonacci[0] = 0;
    fibonacci[1] = 1;

    for (int i = 2; i <= ultimo_indice; ++i) {
        fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
    }

    int casos;
    if (!(std::cin >> casos)) {
        return 0;
    }
    for (int i = 0; i < casos; ++i) {
        int indice;
        std::cin >> indice;
        std::cout << "Fib(" << indice << ") = " << fibonacci[indice] << '\n';
    }
}
