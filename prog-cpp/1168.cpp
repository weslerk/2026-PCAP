// Beecrowd 1168 - LED
// LIAC: Leio os digitos como texto e somo os LEDs de cada um.
#include <iostream>
#include <string>

int main() {
    const int leds_por_digito[] = {6, 2, 5, 5, 4, 5, 6, 3, 7, 6};
    int casos;
    if (!(std::cin >> casos)) {
        return 0;
    }

    for (int i = 0; i < casos; ++i) {
        std::string numero;
        std::cin >> numero;

        int total = 0;
        for (char digito : numero) {
            total += leds_por_digito[digito - '0'];
        }
        std::cout << total << " leds\n";
    }
}
