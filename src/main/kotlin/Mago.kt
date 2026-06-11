// Mago - herda de Personagem > rola 2 dados e fica com o maior (usa a versão sobrecarregada do rolar)
class Mago(nome: String) : Personagem(nome) {

    override fun rolarAtaque(): Int {
        return dado.rolar(2)
    }
}