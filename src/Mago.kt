import kotlin.random.Random

class Mago(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var magia: Int
):Personagem(nome=nome, forca=forca, velocidade=velocidade, vida=vida) {

    override fun usarPoder(inimigo: Personagem) {
        val poderTotalMagia = magia + forca + vida;

        val bonusVelocidade = Random.nextInt(1, 7);
        val velocidadeTotalInimigo = inimigo.velocidade + bonusVelocidade;

        if(velocidadeTotalInimigo > velocidade) {
            println("O ${inimigo.nome} conseguiu desviar do golpe!")
        } else {
            println("O $nome o poder de sua MAGIA!")
            println("VIDA DO INIMIGO ANTES: ${inimigo.vida}")
            println("PODER DE MAGIA: $poderTotalMagia")
            inimigo.vida -= poderTotalMagia;
            println("VIDA DO INIMIGO AGORA: ${inimigo.vida}")
        }
    }
}