import kotlin.random.Random

open class Personagem(
    val nome: String,
    var forca: Int,
    var velocidade: Int,
    var vida: Int,
) {

    fun atacar(inimigo: Personagem) {
        val bonusForca: Int = Random.nextInt(1, 11);
        val forcaTotal = forca + bonusForca;

        println("O $nome fez um ataque com $forcaTotal ponto(s) de dano")
        inimigo.vida -= forcaTotal
        println("A vida atual do ${inimigo.nome} é de ${inimigo.vida} ponto(s)")
    }

    fun defender(heroi: Personagem, inimigo: Personagem) {
        val bonusVelocidadeHeroi = Random.nextInt(1, 11);
        val velocidadeTotalHeroi = velocidade + bonusVelocidadeHeroi;

        val bonusVelocidadeInimigo = Random.nextInt(1, 11);
        val velocidadeTotalInimigo = inimigo.velocidade + bonusVelocidadeInimigo;

        if(velocidadeTotalHeroi > velocidadeTotalInimigo) {
            println("O $nome conseguiu desviar do golpe")
        } else {
            inimigo.atacar(heroi);
        }
    }

    open fun usarPoder(inimigo: Personagem) {
        println("O $nome tentou usar um poder que não existe! Dale cajadada na cara dele.")
        println("${inimigo.nome}: Deve ser drogado!")
    }
}