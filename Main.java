import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<GameCharacter> party = new ArrayList<>();

        party.add(new Warrior("Aldric", 120, 18, 25));
        party.add(new Mage("Elara", 70, 30, 100));
        party.add(new Archer("Kael", 85, 22, 30));

        System.out.println("=== PARTY ROSTER ===");

        for (GameCharacter c : party) {
            System.out.println(c.describeClass());
            c.attack();
            c.rest();
            System.out.println();
        }

        System.out.println("=== CASTERS ===");

        for (GameCharacter c : party) {
            if (c instanceof CasterAbility) {
                CasterAbility caster = (CasterAbility) c;
                caster.castSpell("Fireball");
                System.out.println("Mana left: " + caster.getMana());
            }
        }

        System.out.println();

        System.out.println("=== DEFENDERS ===");

        for (GameCharacter c : party) {
            if (c instanceof Defendable) {
                Defendable defender = (Defendable) c;
                defender.block();
                System.out.println("Defense: " + defender.getDefenseRating());
            }
        }

        int totalHp = 0;

        for (GameCharacter c : party) {
            totalHp += c.getHp();
        }

        System.out.println();
        System.out.println("Total party members: " + party.size());
        System.out.println("Total HP: " + totalHp);
        System.out.println("Party is ready for battle!");
    }
}