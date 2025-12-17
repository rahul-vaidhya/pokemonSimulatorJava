
package pokemon;


public abstract class Water extends Pokemon {


    public Water(String name, int health, int specialMoveDamage) {
        super(name, health, specialMoveDamage);
    }


    public String getType() {
        return "Water";
    }

}