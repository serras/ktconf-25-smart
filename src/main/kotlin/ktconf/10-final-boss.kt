package ktconf

import kotlin.random.Random

interface Adventure {
    val finalBoss: Character
}

context(player: Character) fun planForWizards(wizard: Character.Wizard) { }
context(player: Character) fun planForWarriors(warrior: Character.Warrior) { }

context(player: Character)
fun Adventure.defeatFinalBoss() {
    when (finalBoss) {
        is Character.Wizard ->  // smartcast impossible
            planForWizards(finalBoss)
        is Character.Warrior ->
            planForWarriors(finalBoss)
    }
}

/**
 * In the Land of Thousand Mirrors, nothing is what it looks
 *
 * As the final boss you have a simple warrior... except
 * from time to time it turns into the Dark Mirror Wizard,
 * that can see within the Thousand Mirrors of your own Soul
 */
object LandOfThousandMirrors : Adventure {
    override val finalBoss: Character
        get() = when (Random.nextInt(20)) {
            0 -> Character.Wizard(Element.DARKNESS)
            else -> Character.Warrior(WeaponClass.SWORD)
        }
}

/**
 * Let's try to understand when things are stable
 * by looking at [org.jetbrains.kotlin.types.SmartcastStability]
 */