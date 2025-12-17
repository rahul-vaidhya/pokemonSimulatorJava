# Pokemon Tournament — OakJournal

This small Java project is a simple, instructional Pokemon-style tournament simulator. It provides a command-line interface to create Trainers, assemble teams of Pokemon, and run pairwise showdowns between Trainers. The project is intentionally compact and readable, making it suitable for educational use or small demonstrations.

## Project structure

- `oak/`
  - `OakJournal.java` — main driver / CLI for the tournament. Holds an in-memory array of Trainers and orchestrates user interaction and battles.
- `pokemon/`
  - `Pokemon.java` — base class defining common Pokemon data and behavior (name, type, health, special move damage, getters).
  - `*.java` — concrete Pokemon types (e.g., `Charmander.java`, `Squirtle.java`, `Pikachu.java`, etc.) and elemental type classes (`Fire.java`, `Water.java`, `Grass.java`, `Electric.java`). Concrete Pokemon classes instantiate the base with appropriate type/name and support the constructors used by the CLI.
- `trainer/`
  - `Trainer.java` — represents a trainer, their team (six Pokemon slots), and simple stats (badges, losses). Provides helper methods used by `OakJournal` such as `addPokemon`, `getPokemon`, `getName`, `incrementBadge`, `incrementLoss`, and `isEliminated`.

> The codebase is intentionally small and uses plain Java (no build system required). Files are located under `src` (or the workspace root shown in your environment). The code uses packages `oak`, `pokemon`, and `trainer`.

## High-level behavior / execution flow

1. When started, `OakJournal.main()` constructs a `Scanner` and calls `ap()` to pre-populate the roster with a few example `Trainer`s and Pokemon.
2. A simple text menu is presented:
   - 1 — Add Trainer (interactive creation of name + 6 Pokemon)
   - 2 — Show Trainers (lists currently registered trainers and simple stats)
   - 3 — Battle Trainers (select two trainers by number and run a showdown)
   - 4 — Exit
3. Adding a trainer (`ct()`):
   - Prompts for a trainer name.
   - Prompts the user to select 6 Pokemon by name (from the available options), and enters integer values for health and special-move damage.
   - Uses `cp()` as a factory to map the provided name to a concrete Pokemon class (case-insensitive). If a name is invalid, the user is asked to re-enter.
4. Running a battle (`pb()` -> `rs()`):
   - The user selects two different trainers by the displayed index.
   - The `rs()` method runs up to 6 rounds (one per slot) comparing the Pokemon in corresponding slots.
   - Each round's outcome is computed by `bp(p1, p2)` which:
     - First calls `ta(type1, type2)` to compute type advantage (returns 1 if p1 has advantage, -1 if p2 has advantage, 0 if none).
     - If no type advantage, compares `getHealth()` values to decide the winner.
     - Returns a string like `"<Name> wins"` or `"Draw"`.
   - `rs()` aggregates round wins for each trainer and draws, announces the showdown winner (or draw), and updates trainer stats:
     - Winner: `incrementBadge()` (badge++).
     - Loser: `decrementBadge()` (badge--), `incrementLoss()` (loss++).
   - After the showdown, `ce()` checks if a trainer is eliminated (`isEliminated()` — implementation detail typically checks loss count >= 3) and prints a message. Elimination removal from the roster is performed by `rt()` which shifts the trainer array left and decrements the trainer count.

## Algorithms and processes implemented (detailed)

### 1) Team creation and validation

- `ct()` is interactive and validates numeric input for health and special move damage using `Scanner.hasNextInt()` loops. It uses the `cp()` factory which maps lowercased names (e.g., `"charmander"`) to corresponding constructors (e.g., `new Charmander(health, damage)`).

- If a user provides an invalid Pokemon name, that selection is discarded and the user is asked to re-enter that slot (the loop index is decremented to repeat the slot).

Complexity: negligible for this operation (per-Pokemon constant time). Input validation loops are O(1) for typical use.

### 2) Battle resolution (per-showdown)

- For each of the 6 possible slots (0..5), the driver obtains two Pokemon `p1 = t1.getPokemon(i)` and `p2 = t2.getPokemon(i)`.
- If either slot is empty (`null`), the round is skipped.
- Round decision (`bp(p1,p2)`):
  1. Type advantage: `ta(type1, type2)` encodes classical relations (Fire > Grass, Grass > Water, Water > Fire, Electric > Water, etc.). `ta` returns:
     - `1` if first type has advantage,
     - `-1` if second type has advantage,
     - `0` otherwise.
  2. If `ta` yields non-zero, that decides the round immediately.
  3. If no type advantage, compare `getHealth()` values; higher health wins.
  4. Equal health -> `Draw`.

- The results are returned as simple strings and `rs()` increments counters `w1`, `w2`, or `d` accordingly.

After examining all rounds, `rs()` decides the matchup winner:
- `w1 > w2` -> trainer1 wins => `t1.incrementBadge()`, `t2.decrementBadge()`, `t2.incrementLoss()`
- `w2 > w1` -> trainer2 wins (mirror operations)
- otherwise -> overall draw (no badge changes)

Complexity: O(1) per showdown in practice (6 rounds max). All operations are constant time, so showdown complexity is O(1) with small fixed constant 6.

### 3) Roster management

- Trainers are kept in a fixed-size array `static Trainer[] tr = new Trainer[100]` with `tc` tracking the count. Adding appends to `tr[tc++]`.
- Removal `rt(idx)` shifts elements left from the removed index to the end and decrements `tc`.

Complexity: removal is O(n) in the number of trainers due to shifting, where n <= 100 in this implementation.

### 4) Type-advantage logic

- Encapsulated in `ta(String t1, String t2)` which uses explicit equality checks for known advantageous pairs. It is intentionally simple and easy to extend (add more rules or reverse checks).

Design note: The project uses a small, explicit rule table rather than a generic graph or lookup table. For larger type systems, a map-based or matrix representation would be preferable.

## Data model summary

- Trainer: name, array of up to 6 `Pokemon`, badge count, loss count, methods to add/get Pokemon and manage stats.
- Pokemon (base): name, type string, health, special move damage, accessors. Concrete classes set the type and name appropriately.

## Build & run (Windows PowerShell)

From the `src` directory (the one containing `oak`, `pokemon`, `trainer`):

```powershell
# Compile all Java files into the `out` directory (creates package directories)
javac -d out oak\OakJournal.java pokemon\*.java trainer\*.java

# Run the main program
java -cp out oak.OakJournal
```

Notes:
- The `-d out` option tells `javac` to place compiled `.class` files in `out` preserving package structure.
- If the path to your files contains spaces, quote the full path when invoking commands from other directories.

## Example interaction (short)

- Start the program — menu appears.
- Choose `2` to list pre-populated trainers added by `ap()` (Misty, Brock, Brokey).
- Choose `3` to run a battle. Select trainer numbers (e.g., `1` and `2`) to run the showdown and see per-round results and the final winner.
- Choose `1` to add a new trainer interactively and try a custom battle.

## Known caveats and suggested improvements

- Scanner resource handling: helper methods create new `Scanner` instances and don't always close them. For a short-lived CLI that isn't a huge problem, but you can centralize on a single `Scanner` in `main()` and pass it to helper methods or use try-with-resources.
- Trainer array capacity is fixed (100). For a flexible roster, consider using `ArrayList<Trainer>` instead of a fixed array.
- `ta()` is implemented with explicit if-statements. For extensibility, switch to a `Map<Pair<String,String>, Integer>` or a 2D matrix indexed by an enum representing types.
- Add more robust input parsing and better user feedback for invalid entries.
- Add unit tests for `bp()`, `ta()`, and `rs()` to validate battle logic across edge cases.

## Next steps I can help with

- Add method-level Javadoc tags (`@param`, `@return`) across the code.
- Replace the fixed `Trainer[]` with `ArrayList<Trainer>` and update logic.
- Add unit tests (JUnit) for the core logic (type advantage, Pokemon battle comparisons, elimination rules).
- Produce a recorded sample run (captive run log) in the README.

If you'd like any of those, tell me which and I'll implement them.

---

Generated on the workspace snapshot provided — if you want the README tailored with exact method signatures or additional examples, I can re-generate it after you confirm which portions to expand.
