package ktconf

interface MagicalItem : Item {
    fun use()
}

object Wand : MagicalItem {
    override fun use() {
        println("wooosh")
    }
}

fun check(item: Item) {
    when (item) {
        // note the difference between equality and type check
        // Wand -> item.use()
        is Wand -> item.use()
        else -> println("who knows")
    }
}

fun checkExpanded(item: Item) {
    when {
        // item.equals(Wand) -> item.use()
        item is Wand -> item.use()
        else -> println("who knows")
    }
}

