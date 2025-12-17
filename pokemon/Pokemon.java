
package pokemon;

public abstract class Pokemon {

    private String name;
    private int health;
    private int specialMoveDamage;

    public Pokemon(String name, int health, int specialMoveDamage) {
        this.name = name;
        this.health = health;
        this.specialMoveDamage = specialMoveDamage;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getSpecialMoveDamage() {
        return specialMoveDamage;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public abstract String getType();
}