class Dado(val lados: Int = 20) {

    // rola o dado 1 vez
    fun rolar(): Int {
        return (1..lados).random()
    }

    // Sobrecarga - rola varias vezes e devolve o maior resultado
    fun rolar(vezes: Int): Int {
        var maior = 0
        for (i in 1..vezes) {
            val resultado = rolar()
            if (resultado > maior) {
                maior = resultado
            }
        }
        return maior
    }
}