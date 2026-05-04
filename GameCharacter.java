public abstract class GameCharacter {

    private String name;
    private int hp;
    private int attackPower;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void rest() {
        hp += 10;
        System.out.println(name + " rested and gained 10 HP.");
    }

    public abstract void attack();

    public abstract String describeClass();
}