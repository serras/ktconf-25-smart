package ktconf

fun Character.meltDoor(door: MagicalDoor): Boolean {
    val elt = (this as? Character.Wizard)?.element
    if (elt != Element.FIRE && elt != Element.LIGHTNING) return false
    this.cast(Forge)
    return true
}

/**
 * ### Administrative Normal Form
 *
 * Every function and operator takes only _variables_ as arguments
 */
fun Character.meltDoorANF(door: MagicalDoor): Boolean {
    val character = this as? Character.Wizard
    val elt = character?.element
    val fireCondition = elt != Element.FIRE
    val lightningCondition = elt != Element.LIGHTNING
    val condition = fireCondition && lightningCondition
    if (condition) return false
    this.cast(Forge)
    return true
}

fun Character.meltDoorImplications(door: MagicalDoor): Boolean {
    val character = this as? Character.Wizard
    // character != null ==> this is 🧙
    val elt = character?.element
    // character == null ==> elt == null
    // elt != null ==> character != null

    val fireCondition = elt != Element.FIRE
    // fireCondition == false ==> (elt == Element.FIRE) elt != null
    val lightningCondition = elt != Element.LIGHTNING
    // lightningCondition == false ==> elt != null
    val condition = fireCondition && lightningCondition
    // this is actually a "join node"
    // condition == false ==> (elt != null OR elt != null) elt != null

    if (condition) return false
    // condition == false (otherwise we would have returned)
    // -> elt != null
    // -> character != null
    // -> this is 🧙
    this.cast(Forge)

    return true
}
