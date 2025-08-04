package ktconf

enum class Dragon {
    ENDER,
    DARK {
        val gem: Item = object : Item { }
    };
}

/**
 * How to defeat a dragon:
 * - Attack an Ender dragon 100 times,
 * - Steal the gem of the Spirit dragon.
 */
fun Character.defeat(dragon: Dragon): Unit = when (dragon) {
    Dragon.ENDER -> TODO("attack 100 times")
    Dragon.DARK -> TODO("steal the gem")
}

/**
 * Next, [MagicalDoor]
 */











/*
fun Character.defeatOk(dragon: Dragon) = when (dragon) {
    Dragon.ENDER -> repeat(100) { defaultAttack() }
    Dragon.DARK -> steal(dragon.gem)
}
*/







