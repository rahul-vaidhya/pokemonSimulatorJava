
package pokemon;


public abstract class Fire extends Pokemon {


    public Fire(String name, int health, int specialMoveDamage) {
        super(name, health, specialMoveDamage);
    }


    public String getType() {
        return "Fire";
    }

}