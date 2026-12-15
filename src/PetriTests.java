public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 50, 1.0);

        check("Normal name", m.getName().equals("Bob"));
        check("Normal energy", m.getEnergy() == 50);
        check("Normal metabolism", m.metabolism() == 3);

        m.eat(20);
        check("Eating increases energy", m.getEnergy() == 70);

        m.live();
        check("Living decreases energy", m.getEnergy() == 67);

        m.eat(100);
        check("Maximum energy", m.getEnergy() == 100);

        check("Minimum size", m.setSize(0.5));
        check("Maximum size", m.setSize(10.0));

        check("Invalid size", !m.setSize(-5));
        check("Invalid name", !m.setName(""));
        check("Invalid food", !m.eat(-10));
        check("Invalid NaN", !m.setSize(Double.NaN));

        Microbe invalid = new Microbe("", null, 500, -3);

        check("Default name",
                invalid.getName().equals("microbe"));
        check("Default species",
                invalid.getSpecies().equals("unknown"));
        check("Default energy", invalid.getEnergy() == 50);
        check("Default size", invalid.getSize() == 1.0);

        Microbe parent = new Microbe("Tom", "E.coli", 80, 1.0);
        Microbe daughter = parent.divide();

        check("Division at 80", daughter != null);
        check("Parent energy", parent.getEnergy() == 40);
        check("Daughter generation",
                daughter != null && daughter.getGeneration() == 2);

        Microbe weak = new Microbe("Max", "Bacillus", 1, 2.0);
        weak.live();

        check("Microbe death", !weak.isAlive());
        check("Dead cannot eat", !weak.eat(10));

        PetriDish dish = new PetriDish("Test", 2);

        check("Add microbe", dish.add(parent));
        check("Reject null", !dish.add(null));

        dish.add(weak);

        check("Full dish", !dish.add(m));
        check("Alive count", dish.countAlive() == 1);
        check("Strongest microbe", dish.strongest() == parent);
        check("Average energy", dish.averageEnergy() == 40.0);
        check("Remove dead", dish.removeDead() == 1);
        check("Updated count", dish.getCount() == 1);
        check("Invalid index", dish.get(-1) == null);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}