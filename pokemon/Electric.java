
package pokemon;


public abstract class Electric extends Pokemon {


    public Electric(String name, int health, int specialMoveDamage) {
        super(name, health, specialMoveDamage);
    }


    public String getType() {
        return "Electric";
    }

}