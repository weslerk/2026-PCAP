# Conserto 6: a lista começa em zero e o menu começa em um.
jogos = ["Adivinhe o Número", "Pedra-Papel-Tesoura", "Par ou Ímpar"]

for numero, jogo in enumerate(jogos, start=1):
    print(numero, "-", jogo)

entrada = input("Escolha 1, 2 ou 3: ").strip()
while entrada not in ("1", "2", "3"):
    entrada = input("Opção inválida. Escolha 1, 2 ou 3: ").strip()

opcao = int(entrada)
print("Você escolheu:", jogos[opcao - 1])
