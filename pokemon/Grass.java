
package pokemon;


public abstract class Grass extends Pokemon {


    public Grass(String name, int health, int specialMoveDamage) {
        super(name, health, specialMoveDamage);
    }


    public String getType() {
        return "Grass";
    }

}