@file:OptIn(ExperimentalContracts::class)

package ktconf

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

fun <A> myRequireNotNull(x: A?): A {
    contract {
        // returns means 'returns normally without exceptions'
        returns() implies (x != null)
    }
    return x!!
}

fun Party.printSpellcasterElement() {
    myRequireNotNull(theSpellCaster)
    // notice the smart cast
    println(theSpellCaster.element)
}

fun myRequire(x: Boolean) {
    // contract { }
    if (!x) throw IllegalStateException()
}

fun Party.printHealerElement() {
    myRequire(theHealer is Character.Wizard)
    // this should work
    println(theSpellCaster.element)
}

fun Character.isWizardOfElement(element: Element): Boolean {
    // contract { }
    return this is Character.Wizard && this.element == element
}

/**
 * Next, [meltDoor]
 */