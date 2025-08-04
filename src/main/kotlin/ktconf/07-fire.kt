@file:OptIn(ExperimentalContracts::class)

package ktconf

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

/**
 * 🔥 Light a fire in a magical or mundane way
 */
fun Character.lightAFire1() {
    val mayUseFireball = this is Character.Wizard && element == Element.FIRE
    if (mayUseFireball) {  // this is 🧙
        cast(Fireball)
    } else {
        use(Sticks)
    }
}










fun Character.lightAFire2() {
    val mayUseFireball = this is Character.Wizard && element == Element.FIRE
        // mayUseFireball == true ==> this is 🧙      (implication)
    if (mayUseFireball) { //        |
        // mayUseFireball == true   |                 (fact)
        //                         --->  this is 🧙   (new fact)
        cast(Fireball)
    } else {
        use(Sticks)
    }
}










/**
 * Describes which characters may use a fireball spell
 */
fun Character.mayUseFireball(): Boolean =
    this is Character.Wizard && element == Element.FIRE

fun Character.lightAFire3() {
    // extract the previous condition into a function
    if (mayUseFireball()) {
        cast(Fireball)
    } else {
        use(Sticks)
    }
}










fun Character.mayUseFireballContract(): Boolean {
    contract {
        returns(true) implies (this@mayUseFireballContract is Character.Wizard)
    }
    return this is Character.Wizard && element == Element.FIRE
}