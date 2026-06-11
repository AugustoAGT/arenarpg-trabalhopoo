// agregação
class Duelo(val heroi: Personagem, val inimigo: Personagem) {

    // decide vencedor
    fun disputar(): Personagem {
        // sequencia de 3 rolagens
        val rolagensHeroi = heroi.rolarSequencia()
        val rolagensInimigo = inimigo.rolarSequencia()

        // soma as 3 rolagens de cada um
        val somaHeroi = rolagensHeroi.sum()
        val somaInimigo = rolagensInimigo.sum()

        println("${heroi.nome} rolou: $rolagensHeroi -> soma $somaHeroi")
        println("${inimigo.nome} rolou: $rolagensInimigo -> soma $somaInimigo")

        // compara as somas
        if (somaHeroi > somaInimigo) {
            return heroi
        }
        if (somaInimigo > somaHeroi) {
            return inimigo
        }

        // se empatou, cada um rola 1 dado até desempatar
        println("Empatou! Rolagem decisiva...")
        while (true) {
            val dadoHeroi = heroi.dado.rolar()
            val dadoInimigo = inimigo.dado.rolar()
            println("${heroi.nome}: $dadoHeroi  x  ${inimigo.nome}: $dadoInimigo")

            if (dadoHeroi > dadoInimigo) {
                return heroi
            }
            if (dadoInimigo > dadoHeroi) {
                return inimigo
            }
        }
    }

    // decide o vencedor e dá o xp pra ele
    fun iniciar(): Personagem {
        val vencedor = disputar()

        // descobre quem perdeu
        val perdedor: Personagem
        if (vencedor == heroi) {
            perdedor = inimigo
        } else {
            perdedor = heroi
        }

        val xpGanho = 50 * perdedor.nivel
        println()
        println(">>> ${vencedor.nome} venceu o duelo! (+$xpGanho XP)")
        vencedor.ganharXp(xpGanho)

        return vencedor
    }
}