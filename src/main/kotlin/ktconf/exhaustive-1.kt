package ktconf

/**
 * Exhaustiveness is about recording **negative** type information
 *
 * Given, `val e = x is T`
 * - `e == true ==> x is T` is useful for smart casting
 * - `e == false ==> x !is T` is useful for exhaustiveness
 */
val Character.info: String
    get() = when (this) {
        is Character.Wizard if element != null -> {
            "wizard of element ${element.name.lowercase()}"
        }
        is Character.Wizard -> {
            // this is 🧙
            "wizard with no element"
        }
        // this !is 🧙
        is Character.Warrior -> {
            // this is 🥷
            "warrior specialized in ${weaponClass.name.lowercase()}"
        }
        // this !is 🧙, this !is 🥷
        // are there any remaining cases for this?
    }

/**
 * Next, [defeatWaterBeast]
 */