package ktconf

/**
 * Let's do something mundane in a complicated way
 *
 * (also available in Java [CutTree.cutTree])
 */

fun cutTree(character: Character) = when (character) {

    is Character.Wizard ->  // character is 🧙
        when (character.element) {
            Element.WATER -> character.cast(PressureWater)
            Element.LIGHTNING -> character.cast(LightningBolt)
            else -> character.use(Axe)
        }

    is Character.Warrior    // character is 🥷
        if character.weaponClass == WeaponClass.SWORD ->
            character.attack(BigSword)

    else -> character.use(Axe)

}










fun cutTreeAllGuards(character: Character) = when (character) {
    /* Using only guards */
    is Character.Wizard if character.element == Element.WATER ->
        character.cast(PressureWater)
    is Character.Wizard if character.element == Element.LIGHTNING ->
        character.cast(LightningBolt)
    is Character.Warrior if character.weaponClass == WeaponClass.SWORD ->
        character.attack(BigSword)
    else -> character.use(Axe)
}

fun cutTreeIfs(character: Character) {
    if (character is Character.Wizard && character.element == Element.WATER) {
        character.cast(PressureWater)
    } else if (character is Character.Wizard && character.element == Element.LIGHTNING) {
        character.cast(LightningBolt)
    } else if (character is Character.Warrior) {
        character.attack(BigSword)
    } else {
        character.use(Axe)
    }
}

/**
 * Next, [CutTreeDiff]
 */
