public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 15);

        dish.add(new Microbe("Abilmansur", "E.coli", 95, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 70, 1.5));
        dish.add(new Microbe("Max", "Bacillus", 10, 4.0));
        dish.add(new Microbe("Alex", "Bacillus", 60, 2.0));
        dish.add(new Microbe("Tom", "E.coli", 85, 1.0));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input: " + invalid);

        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            if (i == 2 || i == 4) {
                dish.feedAll(20);
            }

            int divisions = dish.tick();

            System.out.println("New microbes: " + divisions);
            dish.printReport();

            int removed = dish.removeDead();
            System.out.println("Dead microbes removed: " + removed);
            System.out.println();
        }

        System.out.println("Final results:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n",
                dish.averageEnergy());
    }
}