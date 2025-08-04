package ktconf;

public class CutTree {
    static void cutTree(Character character) {
        switch (character) {
            case Character.Wizard wizard -> {
                switch (wizard.getElement()) {
                    case WATER -> wizard.cast(PressureWater.INSTANCE);
                    case LIGHTNING -> wizard.cast(LightningBolt.INSTANCE);
                    default -> character.use(Axe.INSTANCE);
                }
            }

            case Character.Warrior warrior
                when warrior.getWeaponClass() == WeaponClass.SWORD -> {
                warrior.attack(BigSword.INSTANCE);
            }

            default -> {
                character.use(Axe.INSTANCE);
            }
        }
    }
}