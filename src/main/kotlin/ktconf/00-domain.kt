package ktconf

interface Spell
interface Item
interface Weapon

enum class Element {
    FIRE, WATER, NATURE, LIGHTNING, DARKNESS;
}

enum class WeaponClass {
    SWORD, STICK, BOW;
}

sealed interface Character {
    fun use(item: Item) { }
    fun steal(item: Item) { }

    data class Wizard(val element: Element?): Character {
        fun cast(spell: Spell) { }
    }

    data class Warrior(val weaponClass: WeaponClass): Character {
        fun attack(weapon: Weapon) { }
    }
}

/**
 * A few spells, weapons, and items...
 */

object Fireball : Spell
object PressureWater : Spell
object LightningBolt : Spell
object Forge : Spell
object Smash : Spell

object BigSword : Weapon

object Axe : Item
object Sticks : Item

/**
 * A utility method
 */

fun Character.defaultAttack() = when (this) {
    is Character.Wizard -> cast(Smash)
    is Character.Warrior -> attack(BigSword)
}

/**
 * Next, [cutTree]
 */