package ktconf

fun Character.defeatWaterBeast(): Boolean {
    if (this is Character.Warrior) return false
    // Q1: why does this not work?
    this.cast(PressureWater)
    // Q2: why is this non-exhaustive? (before 2.3, at least ;)
    when (this) {
        is Character.Wizard -> this.cast(PressureWater)
    }
}