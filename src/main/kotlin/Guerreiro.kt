// Guerreiro - herda de Personagem > ganha +3 fixo em cada rolagem
class Guerreiro(nome: String) : Personagem(nome) {

    override fun rolarAtaque(): Int {
        return dado.rolar() + 3
    }
}