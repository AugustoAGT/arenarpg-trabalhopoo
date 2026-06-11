// Classe mãe - abstrata = não pode criar direto
abstract class Personagem(val nome: String) {

    var nivel = 1
    var xp = 0
    var vitorias = 0

    // composição - o personagem cria o próprio dado dele
    val dado = Dado()

    init {
        // não deixa criar 'personagem sem nome
        require(nome.isNotBlank()) { "O nome nao pode ser vazio!" }
    }

    // metodo abstrato - cada classe (Guerreiro/Mago) rola do seu jeito
    abstract fun rolarAtaque(): Int
    fun rolarSequencia(): List<Int> {
        val resultados = mutableListOf<Int>()
        for (i in 1..3) {
            resultados.add(rolarAtaque())
        }
        return resultados
    }

    // regra de negócio - ganhar xp e subir de nivel
    fun ganharXp(qtd: Int) {
        xp = xp + qtd
        vitorias = vitorias + 1

        // se juntou xp suficiente, sobe de nivel
        if (xp >= nivel * 100) {
            xp = xp - nivel * 100
            subirNivel()
        }
    }

    fun subirNivel() {
        nivel = nivel + 1
        println("*** $nome subiu para o nivel $nivel! ***")
    }

    // toString
    override fun toString(): String {
        return "$nome (${this::class.simpleName}) - nivel $nivel, $vitorias vitorias"
    }
}