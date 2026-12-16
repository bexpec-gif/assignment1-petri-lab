public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Bexultan", "E.coli", 70, 1.0));
        dish.add(new Microbe("Alpha", "E.coli", 85, 1.5));
        dish.add(new Microbe("Giant", "Bacillus", 35, 5.0));
        dish.add(new Microbe("Tiny", "Bacillus", 50, 0.5));
        dish.add(new Microbe("Delta", "Streptococcus", 60, 2.0));

        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            if (t == 1) {
                dish.feedAll(15);
            } else if (t == 6) {
                dish.feedAll(10);
            }
            int born = dish.tick();
            System.out.println("\nDaughters added on tick " + t + ": " + born);
            dish.printReport();

            if (t == 4 || t == 8) {
                int removed = dish.removeDead();
                if (removed > 0) {
                    System.out.println("Removed dead microbes: " + removed);
                }
            }
        }

        System.out.println("\n=== Final Summary ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
