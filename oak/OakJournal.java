

package oak;
import java.util.Scanner;
import pokemon.*;
import trainer.Trainer;

public class OakJournal {



    static Trainer[] tr = new Trainer[100];
    static int tc = 0;




    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);

        ap();


        while (true) {

            System.out.println("\n===== Pokemon Battle Tournament Menu =====");

            System.out.println("1. Add Trainer");
            System.out.println("2. Show Trainers");
            System.out.println("3. Battle Trainers");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    if (tc >= tr.length) {
                        System.out.println("Maximum number of trainers reached.");
                    } else {
                        tr[tc++] = ct();
                    }
                    break;
                case 2:
                    st();
                    break;
                case 3:
                    if (tc < 2) {
                        System.out.println("Need at least two trainers to battle.");
                        break;
                    }
                    pb(sc);
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }




    public static void ap() {
        Trainer m = new Trainer("Misty");
        m.addPokemon(new Vulpix(50, 9), 0);
        m.addPokemon(new Greninja(50, 13), 1);
        m.addPokemon(new Psyduck(50, 7), 2);
        m.addPokemon(new Bulbasaur(50, 8), 3);
        m.addPokemon(new Squirtle(50, 10), 4);
        m.addPokemon(new Chikorita(50, 6), 5);
        tr[tc++] = m;

        Trainer b = new Trainer("Brock");
        b.addPokemon(new Charmander(40, 10), 0);
        b.addPokemon(new Squirtle(45, 8), 1);
        b.addPokemon(new Bulbasaur(48, 7), 2);
        b.addPokemon(new Psyduck(43, 6), 3);
        b.addPokemon(new Chikorita(42, 7), 4);
        b.addPokemon(new Pikachu(40, 9), 5);
        tr[tc++] = b;

        Trainer bk = new Trainer("Brokey");
        bk.addPokemon(new Squirtle(45, 8), 0);
        bk.addPokemon(new Bulbasaur(48, 7), 1);
        bk.addPokemon(new Psyduck(43, 6), 2);
        bk.addPokemon(new Charmander(40, 10), 3);
        bk.addPokemon(new Chikorita(42, 7), 4);
        bk.addPokemon(new Pikachu(40, 9), 5);
        tr[tc++] = bk;
    }




    public static void st() {
        System.out.println("\nCurrent Trainers:");
        int idx = 1;

        for (int i = 0; i < tc; i++) {
            Trainer t = tr[i];
            System.out.printf("%d) %s (Badges: %d, Losses: %d)\n",
                    idx++, t.getName(), t.getBadgeCount(), t.getLossCount());
        }
        System.out.println();

    }




    public static void pb(Scanner sc) {
        st();
        System.out.print("Select Trainer 1 by number: ");
        int t1 = sc.nextInt() - 1;
        sc.nextLine();

        System.out.print("Select Trainer 2 by number: ");
        int t2 = sc.nextInt() - 1;
        sc.nextLine();

        if (t1 < 0 || t1 >= tc || t2 < 0 || t2 >= tc) {
            System.out.println("Invalid trainer selection. Please try again.");
            return;
        }

        if (t1 == t2) {
            System.out.println("A trainer cannot battle themselves. Please select two different trainers.");
            return;
        }

        Trainer tr1 = tr[t1];
        Trainer tr2 = tr[t2];

        if (tr1 == null || tr2 == null) {
            System.out.println("One of the selected trainers has been eliminated.");
            return;
        }

        System.out.println("\n=== Starting Showdown ===");

        rs(tr1, tr2);

        if (tr1.isEliminated()) {
            System.out.println("Trainer " + tr1.getName() + " has been eliminated.");
            rt(t1);

            if (t2 > t1) t2--;
        }
        if (tr2.isEliminated()) {
            System.out.println("Trainer " + tr2.getName() + " has been eliminated.");
            rt(t2);
        }
    }




    public static void rt(int idx) {
        for (int i = idx; i < tc - 1; i++) {
            tr[i] = tr[i + 1];
        }
        tr[tc - 1] = null;
        tc--;
    }




    public static Trainer ct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter Trainer name: ");
        String tn = sc.nextLine();

        Trainer nt = new Trainer(tn);

        System.out.println("Select 6 Pokemon for your team:");
        System.out.println("Options: Charmander, Vulpix, Squirtle, Psyduck, Greninja, Bulbasaur, Chikorita, Pikachu");

        for (int i = 0; i < 6; i++) {
            System.out.printf("Select Pokemon %d: ", i + 1);
            String pn = sc.nextLine().trim();

            System.out.printf("Enter health for %s: ", pn);
            int h;
            while (true) {
                if (sc.hasNextInt()) {
                    h = sc.nextInt();
                    sc.nextLine();
                    break;
                } else {
                    System.out.print("Please enter a valid integer for health: ");
                    sc.next();
                }
            }

            System.out.printf("Enter special move damage for %s: ", pn);
            int smd;
            while (true) {
                if (sc.hasNextInt()) {
                    smd = sc.nextInt();
                    sc.nextLine();
                    break;
                } else {
                    System.out.print("Please enter a valid integer for special move damage: ");
                    sc.next();
                }
            }

            Pokemon p = cp(pn, h, smd);
            if (p != null) {
                nt.addPokemon(p, i);
            } else {
                System.out.println("Invalid Pokemon name, please try again.");
                i--;
            }
        }
        System.out.println("Trainer " + tn + " created successfully!\n");
        return nt;
    }




    public static Pokemon cp(String n, int h, int smd) {
        switch (n.toLowerCase()) {
            case "charmander":
                return new Charmander(h, smd);
            case "vulpix":
                return new Vulpix(h, smd);
            case "squirtle":
                return new Squirtle(h, smd);
            case "psyduck":
                return new Psyduck(h, smd);
            case "greninja":
                return new Greninja(h, smd);
            case "bulbasaur":
                return new Bulbasaur(h, smd);
            case "chikorita":
                return new Chikorita(h, smd);
            case "pikachu":
                return new Pikachu(h, smd);
            default:
                return null;
        }
    }




    public static void rs(Trainer t1, Trainer t2) {
        System.out.printf("\nShowdown: Trainer %s vs Trainer %s\n", t1.getName(), t2.getName());

        int w1 = 0;
        int w2 = 0;
        int d = 0;

        for (int i = 0; i < 6; i++) {
            Pokemon p1 = t1.getPokemon(i);
            Pokemon p2 = t2.getPokemon(i);
            if (p1 == null || p2 == null)
                continue;

            String r = bp(p1, p2);
            System.out.printf("Round %d: %s (%s) vs %s (%s) - Result: %s\n", i + 1,
                    p1.getName(), p1.getType(), p2.getName(), p2.getType(), r);

            if ("Draw".equals(r)) {
                d++;
            } else if ((p1.getName() + " wins").equals(r)) {
                w1++;
            } else if ((p2.getName() + " wins").equals(r)) {
                w2++;
            }
        }

        if (w1 > w2) {
            System.out.printf("\nWinner: %s by %d to %d (Draws: %d)\n\n", t1.getName(), w1, w2, d);
            t1.incrementBadge();
            t2.decrementBadge();
            t2.incrementLoss();
        } else if (w2 > w1) {
            System.out.printf("\nWinner: %s by %d to %d (Draws: %d)\n\n", t2.getName(), w2, w1, d);
            t2.incrementBadge();
            t1.decrementBadge();
            t1.incrementLoss();
        } else {
            System.out.printf("\nShowdown ended in a draw: %d wins each (Draws: %d)\n\n", w1, d);
        }

        ce(t1);
        ce(t2);
    }




    public static String bp(Pokemon p1, Pokemon p2) {
        int adv = ta(p1.getType(), p2.getType());

        if (adv == 1) return p1.getName() + " wins";
        if (adv == -1) return p2.getName() + " wins";

        if (p1.getHealth() > p2.getHealth()) return p1.getName() + " wins";
        else if (p2.getHealth() > p1.getHealth()) return p2.getName() + " wins";

        return "Draw";
    }




    public static int ta(String t1, String t2) {

        if (t1.equals("Fire") && t2.equals("Grass")) return 1;

        if (t1.equals("Grass") && t2.equals("Water")) return 1;

        if (t1.equals("Water") && t2.equals("Fire")) return 1;

        if (t1.equals("Electric") && t2.equals("Water")) return 1;

        if (t2.equals("Fire") && t1.equals("Grass")) return -1;

        if (t2.equals("Grass") && t1.equals("Water")) return -1;

        if (t2.equals("Water") && t1.equals("Fire")) return -1;

        if (t2.equals("Electric") && t1.equals("Water")) return -1;

        if (t2.equals("Grass") && t1.equals("Electric")) return -1;

        if (t1.equals("Electric") && t2.equals("Grass")) return -1;

        return 0;
    }




    public static void ce(Trainer t) {

        if (t.isEliminated()) {
            System.out.printf("Trainer %s has been eliminated after 3 losses.\n", t.getName());
        }
    }

}
