import kotlin.random.Random

class Ladino(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var sagacidade: Int
): Personagem(nome=nome, forca=forca, velocidade=velocidade, vida=vida) {
        override fun usarPoder(inimigo: Personagem) {
            val bonusSagacidade: Int = Random.nextInt(1, 11);
            val sagacidadeTotal = sagacidade + bonusSagacidade;

            println("O $nome fez um ataque com $sagacidadeTotal ponto(s) de dano")
            inimigo.vida -= sagacidadeTotal
            println("A vida atual do ${inimigo.nome} é de ${inimigo.vida} ponto(s)")
        }
}