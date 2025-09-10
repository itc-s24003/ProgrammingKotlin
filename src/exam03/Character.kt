package exam03

fun main() {
    val player = Human(
        maxHp = 100,
        hp = 100,
        maxMp = 30,
        mp = 30,
        strength = 20,
        stamina = 10,
        weapon = 10,
        armor = 5
    )

    val goblin = Goblin()

    println("Battle Start!")
    println("Player HP: ${player.hp}, Goblin HP: ${goblin.hp}")

    player.attackTo(goblin)
    println("Goblin HP after attack: ${goblin.hp}")

    goblin.attackTo(player)
    println("Player HP after attack: ${player.hp}")
}

class Goblin : Enemy(
    maxHp = 50,
    hp = 50,
    maxMp = 10,
    mp = 10,
    attack = 15,
    defense = 5
)


