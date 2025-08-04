package ktconf

/**
 * A simplified version of [mainElement]
 */
val Party.spellcasterElement1: Element?
    get() = when {
        theSpellCaster == null -> null
        else -> theSpellCaster.element
    }

/**
 * ## Kotlin tracks nullability in the types!
 *
 * - `x != null` is equivalent to `x is Any`
 * - `x == null` is equivalent to `x is Nothing?`
 */
val Party.spellcasterElement2: Element?
    get() = TODO()










val Party.spellcasterElement2Ok: Element?
    get() = when {
        theSpellCaster is Nothing?     // Character.Wizard? & Nothing?
            -> null
        theSpellCaster is Any          // Character.Wizard? & Any
            -> theSpellCaster.element
        else
            -> error("let's make the compiler happy")
    }