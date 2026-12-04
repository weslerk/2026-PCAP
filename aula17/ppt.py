# =========================================================================
# Disciplina  : Pensamento Computacional, Algoritmos e Programação (PCAP)
# Aula        : 17
# Projeto     : Jogo "Pedra, Papel e Tesoura"
# Arquivo     : ppt.py
# Autor       : Wesley Gustavo dos Santos Rodrigues
# =========================================================================

from random import choice

JOGADAS = ["pedra", "papel", "tesoura"]
ABREVIACOES = {"pe": "pedra", "pa": "papel", "te": "tesoura"}


def resultado(jogador, computador):
    if jogador == computador:
        return "empate"
    vence = {"pedra": "tesoura", "papel": "pedra", "tesoura": "papel"}
    return "jogador" if vence[jogador] == computador else "computador"


def ler_jogada():
    while True:
        texto = input("Pedra, papel ou tesoura (pe, pa, te): ").lower().strip()
        jogada = ABREVIACOES.get(texto, texto)
        if jogada in JOGADAS:
            return jogada
        print("Jogada inválida. Tente novamente.")


def jogar():
    placar = {"jogador": 0, "computador": 0}
    for rodada in range(1, 6):
        jogador, computador = ler_jogada(), choice(JOGADAS)
        vencedor = resultado(jogador, computador)
        if vencedor != "empate":
            placar[vencedor] += 1
        print(f"Rodada {rodada}: {jogador} contra {computador} ({vencedor}).")
    print(f"Placar final: {placar['jogador']} × {placar['computador']}.")


if __name__ == "__main__":
    jogar()
