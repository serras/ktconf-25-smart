package ktconf

/**
 * Every sensible RPG party needs one of each
 */
data class Party(
    val theSpellCaster: Character.Wizard?,
    val thePuncher: Character.Warrior?,
    /**
     * A wizard with healing spells,
     * or another character which can use potions
     */
    val theHealer: Character?,
)

val Party.mainElement: Element?
    get() = when {
        theSpellCaster != null -> theSpellCaster.element
        theHealer is Character.Wizard -> theHealer.element
        else -> null
    }

/**
 * ## But you said smart casting only tracks types!
 */
object PartySurprise

/**
 * Next, [spellcasterElement1]
 */