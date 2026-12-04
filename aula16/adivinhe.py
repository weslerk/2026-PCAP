# =========================================================================
# Disciplina  : Pensamento Computacional, Algoritmos e Programação (PCAP)
# Aula        : 16
# Projeto     : Jogo "Adivinhe o Número"
# Arquivo     : adivinhe.py
# Autor       : Wesley Gustavo dos Santos Rodrigues
# Data        : 25/06/2026
# =========================================================================

from random import randint

NIVEIS = [("Fácil", 10, 3), ("Médio", 100, 5), ("Impossível", 1000, 10)]


def ler_numero(mensagem, minimo, maximo):
    while True:
        texto = input(mensagem).strip()
        if texto.isdecimal() and len(texto) <= len(str(maximo)):
            numero = int(texto)
            if minimo <= numero <= maximo:
                return numero
        print(f"Digite um inteiro de {minimo} a {maximo}.")


def jogar(maximo, chances):
    secreto = randint(1, maximo)
    for restantes in range(chances - 1, -1, -1):
        palpite = ler_numero(f"Seu palpite (1 a {maximo}): ", 1, maximo)
        if palpite == secreto:
            print(f"Acertou! O número era {secreto}.")
            return
        dica = "Muito baixo." if palpite < secreto else "Muito alto."
        print(f"{dica} Chances restantes: {restantes}.")
    print(f"Fim de jogo. O número era {secreto}.")


def principal():
    while True:
        for opcao, (nome, maximo, chances) in enumerate(NIVEIS, start=1):
            print(f"{opcao} - {nome} (1 a {maximo}, {chances} chances)")
        opcao = ler_numero("Nível: ", 1, len(NIVEIS))
        _, maximo, chances = NIVEIS[opcao - 1]
        jogar(maximo, chances)
        if ler_numero("Jogar de novo? [1] Sim [0] Não: ", 0, 1) == 0:
            return


if __name__ == "__main__":
    principal()
