public class Main {
    public static void main(String[] args) {

        RPGCharacter arthur = new RPGCharacter(5, "Arthur", 100);
        RPGCharacter lancelot = new RPGCharacter(4, "Lancelot", 110);

        System.out.println("=== Initial Status ===");
        System.out.println(arthur.getName() + " | HP: " + arthur.getHp() + " | Mana: " + arthur.getMana() + " | Speed: " + arthur.getRunSpeed());
        System.out.println(lancelot.getName() + " | HP: " + lancelot.getHp() + " | Mana: " + lancelot.getMana() + " | Speed: " + lancelot.getRunSpeed());
        System.out.println();

        Sword excalibur = new Sword(40, 1);
        Shield aegis = new Shield(15, 1);
        Sword rapier = new Sword(35, 2);

        arthur.equipSword(excalibur);
        arthur.equipShield(aegis);
        lancelot.equipSword(rapier);

        System.out.println("=== After Equipping Items (Notice Speed Reduction) ===");
        System.out.println(arthur.getName() + " Speed: " + arthur.getRunSpeed());
        System.out.println(lancelot.getName() + " Speed: " + lancelot.getRunSpeed());
        System.out.println();

        excalibur.levelUp();
        aegis.levelUp();
        System.out.println("=== Upgrading Arthur's Equipment ===");
        System.out.println("Excalibur Level: " + excalibur.getLevel() + " | Damage: " + excalibur.getDamage());
        System.out.println("Aegis Level: " + aegis.getLevel() + " | Defense: " + aegis.getDefense());
        System.out.println();

        System.out.println("=== Combat Start ===");
        double dmg1 = arthur.attack(lancelot);
        System.out.println(arthur.getName() + " attacks " + lancelot.getName() + " for " + dmg1 + " damage!");
        System.out.println(lancelot.getName() + " remaining HP: " + lancelot.getHp());

        double dmg2 = lancelot.attack(arthur);
        System.out.println(lancelot.getName() + " counterattacks " + arthur.getName() + " for " + dmg2 + " damage (mitigated by shield)!");
        System.out.println(arthur.getName() + " remaining HP: " + arthur.getHp());
        System.out.println();

        arthur.unequipShield();
        System.out.println("=== Arthur Unequips Shield ===");
        System.out.println(arthur.getName() + " current Speed: " + arthur.getRunSpeed());
        System.out.println("Is Arthur still alive? " + arthur.isAlive());
        System.out.println();

        System.out.println("=== Edge Cases Test ===");
        arthur.attack(arthur);
        while (lancelot.isAlive()) {
            arthur.attack(lancelot);
        }
        System.out.println("Is Lancelot alive? " + lancelot.isAlive());
        arthur.attack(lancelot);
        lancelot.attack(arthur);
        lancelot.unequipSword();
        System.out.println("Lancelot still holding sword after death? " + (lancelot.getSword() != null));
    }
}