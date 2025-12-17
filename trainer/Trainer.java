
package trainer;

import pokemon.Pokemon;


public class Trainer {


    private String name;

    private Pokemon[] pokemons;

    private int badgeCount;

    private int losses;


    public Trainer(String name) {
        this.name = name;
        this.pokemons = new Pokemon[6];
        this.badgeCount = 0;
        this.losses = 0;
    }


    public void addPokemon(Pokemon p, int slot) {
        if (slot >= 0 && slot < 6) {
            pokemons[slot] = p;
        }
    }


    public String getName() {
        return name;
    }


    public Pokemon getPokemon(int slot) {
        return pokemons[slot];
    }


    public void incrementBadge() {
        badgeCount++;
    }


    public void decrementBadge() {
        if (badgeCount != 0) {
            badgeCount--;
        }
    }


    public int getBadgeCount() {
        return badgeCount;
    }


    public void incrementLoss() {
        losses++;
    }


    public boolean isEliminated() {
        return losses >= 3;
    }


    public int getLossCount() {
        return losses;
    }


}