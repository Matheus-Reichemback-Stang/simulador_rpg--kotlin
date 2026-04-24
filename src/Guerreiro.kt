import kotlin.random.Random

class Guerreiro(
    nome: String,
    forca: Int,
    velocidade: Int,
    vida: Int,
    var defesa: Int
): Personagem(nome=nome, forca=forca, velocidade=velocidade, vida=vida)
{
    override fun usarPoder(inimigo: Personagem) {
        val bonusForcaInimigo = Random.nextInt(1, 7);
        var ataqueTotalInimigo = inimigo.forca + bonusForcaInimigo

        if(defesa <= 0) {
            println("O $nome não tem mais cargas para usar seu poder!")
        } else if(defesa >= ataqueTotalInimigo) {
            println("O $nome usou seu poder DEFESA!")
            println("PONTOS DE DEFESA ANTES: $defesa");
            println("PONTOS DE ATAQUE: $ataqueTotalInimigo");
            defesa -= ataqueTotalInimigo;
            println("PONTOS DE DEFESA AGORA: $defesa");
        } else {
            println("O $nome usou seu poder DEFESA mas ainda assim levou dano!")
            println("PONTOS DE DEFESA ANTES: $defesa");
            println("PONTOS DE ATAQUE: $ataqueTotalInimigo");
            ataqueTotalInimigo -= defesa;
            defesa = 0;
            println("PONTOS DE DEFESA AGORA: $defesa");
            vida -= ataqueTotalInimigo;
            println("VIDA APÓS ATAQUE: $vida")
        }
    }
}