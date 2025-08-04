package ktconf

/**
 * Magical doors require a specific spell to be opened
 */
interface MagicalDoor : Item {
    val openingSpell: Spell
}

/**
 * That sounds easy for a wizard
 */
fun Character.open(door: MagicalDoor) {
    this as Character.Wizard
    cast(door.openingSpell)
}

/**
 * # What is going on here?
 */
object OpenMagicalDoorQuestion










fun Character.openRewritten(door: MagicalDoor) {
    if (this is Character.Wizard) {
        cast(door.openingSpell)
    } else {
        throw ClassCastException()
    }
}

fun Character.openRewritten2(door: MagicalDoor) {
    if (this is Character.Wizard) {
        // do nothing
    } else {
        throw ClassCastException()
    }
    cast(door.openingSpell)
}