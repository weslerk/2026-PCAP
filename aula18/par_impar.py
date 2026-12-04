# =========================================================================
# Disciplina  : Pensamento Computacional, Algoritmos e Programação (PCAP)
# Aula        : 18
# Projeto     : Jogo "Par ou Ímpar"
# Arquivo     : par_impar.py
# Autor       : Wesley Gustavo dos Santos Rodrigues
# =========================================================================

from random import randint


def ler_entre(mensagem, minimo, maximo):
    while True:
        texto = input(mensagem).strip()
        if texto.isdecimal() and len(texto) <= len(str(maximo)):
            numero = int(texto)
            if minimo <= numero <= maximo:
                return numero
        print(f"Digite um número de {minimo} a {maximo}.")


def ler_aposta():
    while True:
        aposta = input("Par ou ímpar? ").lower().strip()
        if aposta == "ímpar":
            aposta = "impar"
        if aposta in ("par", "impar"):
            return aposta
        print("Escolha par ou ímpar.")


def quem_venceu(soma, aposta):
    paridade = "par" if soma % 2 == 0 else "impar"
    return "jogador" if paridade == aposta else "computador"


def jogar():
    modo = ler_entre("Dificuldade [1] Fácil (0–5) [2] Difícil (0–10): ", 1, 2)
    limite = 5 if modo == 1 else 10
    placar = {"jogador": 0, "computador": 0}
    for rodada in range(1, 6):
        jogador = ler_entre(f"Escolha um número de 0 a {limite}: ", 0, limite)
        aposta = ler_aposta()
        computador = randint(0, limite)
        soma = jogador + computador
        vencedor = quem_venceu(soma, aposta)
        placar[vencedor] += 1
        print(f"Rodada {rodada}: {jogador} + {computador} = {soma} ({vencedor}).")
    print(f"Placar final: {placar['jogador']} × {placar['computador']}.")


if __name__ == "__main__":
    jogar()
