import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Pokemon> pokedex = new ArrayList<>();

        int val;

        do {
            System.out.println("1 - Új");
            System.out.println("2 - Listázás");
            System.out.println("3 - Támadás");
            System.out.println("4 - Legerősebb");
            System.out.println("0 - Kilép");
            val = sc.nextInt();
            switch (val) {

                case 1:

                    System.out.println("Típus:");
                    System.out.println("1 - Tűz");
                    System.out.println("2 - Víz");
                    System.out.println("3 - Növény");

                    int tipus = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Név: ");
                    String nev = sc.nextLine();

                    System.out.print("Szint: ");
                    int szint = sc.nextInt();

                    System.out.print("HP: ");
                    int hp = sc.nextInt();

                    Skill skill = null;

                    if (tipus == 1) {

                        System.out.println("Skill:");
                        System.out.println("1 - Flame Burst");
                        System.out.println("2 - Fire Ball");

                        int s = sc.nextInt();

                        if (s == 1) skill = new FlameBurst();
                        if (s == 2) skill = new FireBall();

                        pokedex.add(new TuzPokemon(nev, szint, hp, skill));
                    }

                    if (tipus == 2) {

                        System.out.println("Skill:");
                        System.out.println("1 - Water Gun");
                        System.out.println("2 - Hydro Pump");

                        int s = sc.nextInt();

                        if (s == 1) skill = new WaterGun();
                        if (s == 2) skill = new HydroPump();

                        pokedex.add(new VizPokemon(nev, szint, hp, skill));
                    }

                    if (tipus == 3) {

                        System.out.println("Skill:");
                        System.out.println("1 - Leaf Blade");
                        System.out.println("2 - Vine Whip");

                        int s = sc.nextInt();

                        if (s == 1) skill = new LeafBlade();
                        if (s == 2) skill = new VineWhip();

                        pokedex.add(new NovenyPokemon(nev, szint, hp, skill));

                    }

                    break;

                case 2:

                    for (Pokemon p : pokedex)
                        System.out.println(p);

                    break;

                case 3:

                    for (Pokemon p : pokedex)
                        p.tamadas();

                    break;

                case 4:

                    Pokemon max = pokedex.getFirst();

                    for (Pokemon p : pokedex)
                        if (p.getSebzes() > max.getSebzes())
                            max = p;

                    System.out.println("Legerősebb: " + max);

                    break;
            }

        } while (val != 0);
    }
}