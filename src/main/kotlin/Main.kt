fun main() {
    println("=== Bem-vindo a Arena RPG! ===")
    println()

    // escolha do nome
    print("Digite o nome do seu heroi: ")
    var nome = readLine()
    while (nome == null || nome.isBlank()) {
        print("Nome invalido! Digite de novo: ")
        nome = readLine()
    }

    // escolha da classe
    println("Escolha a classe:")
    println("  1 - Guerreiro (ganha +1 em cada rolagem)")
    println("  2 - Mago (rola 2 dados e pega o maior)")
    print("> ")
    var opcao = readLine()?.toIntOrNull()
    while (opcao != 1 && opcao != 2) {
        print("Opcao invalida! Digite 1 ou 2: ")
        opcao = readLine()?.toIntOrNull()
    }

    // criação do personagem
    val heroi: Personagem
    if (opcao == 1) {
        heroi = Guerreiro(nome)
    } else {
        heroi = Mago(nome)
    }

    // criação do inimigo
    val inimigo: Personagem
    val sorteio = Dado(2).rolar()
    if (sorteio == 1) {
        inimigo = Guerreiro("Aragorn")
    } else {
        inimigo = Mago("Saruman")
    }

    println()
    println("${heroi.nome} (${heroi::class.simpleName}) entra na arena!")
    println("Seu oponente: ${inimigo.nome} (${inimigo::class.simpleName})")

    // criação do duelo
    val duelo = Duelo(heroi, inimigo)

    // continuar ou finalizar
    var jogando = true
    while (jogando) {
        println()
        println("[aperte Enter para rolar seus 3 dados]")
        readLine()

        duelo.iniciar()

        println()
        print("Jogar de novo? (s/n) > ")
        val resposta = readLine()
        if (resposta != "s" && resposta != "S") {
            jogando = false
        }
    }

    // resultado
    println()
    println("=== Resultado ===")
    println(heroi)
    println(inimigo)
    println()
    println("Obrigado por ter jogado, aventureiro!")
}