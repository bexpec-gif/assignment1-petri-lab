public class PetriTests {
    private static int passed = 0, failed = 0;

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
        // Normal cases
        Microbe m1 = new Microbe("A", "E.coli");
        check("normal: eat increases energy", m1.eat(20) && m1.getEnergy() == 70);

        Microbe m2 = new Microbe("B", "E.coli", 50, 1.5);
        check("normal: metabolism rounds up", m2.metabolism() == 5);

        Microbe p = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = p.divide();
        check("normal: divide splits energy and creates daughter",
                d != null && p.getEnergy() == 45 && d.getEnergy() == 45
                        && d.getGeneration() == 2 && d.getName().equals("Bob-g2"));

        PetriDish dRem = new PetriDish("Lab", 5);
        Microbe a = new Microbe("A", "E.coli", 50, 1.0);
        Microbe b = new Microbe("B", "E.coli", 0, 1.0);
        Microbe c = new Microbe("C", "E.coli", 60, 1.0);
        dRem.add(a);
        dRem.add(b);
        dRem.add(c);
        b.live();
        int removed = dRem.removeDead();
        check("normal: removeDead shifts left without gaps",
                removed == 1 && dRem.getCount() == 2
                        && dRem.get(0) == a && dRem.get(1) == c && dRem.get(2) == null);

        // Boundary cases
        Microbe z = new Microbe("Zero", "E.coli", 0, 1.0);
        boolean aliveBefore = z.isAlive();
        z.live();
        check("boundary: energy 0 alive until first live()",
                aliveBefore && !z.isAlive() && z.getEnergy() == 0);

        Microbe ov = new Microbe("Max", "E.coli", 90, 1.0);
        check("boundary: eat caps at 100 without overflow",
                ov.eat(Integer.MAX_VALUE) && ov.getEnergy() == 100);

        Microbe m79 = new Microbe("M79", "E.coli", 79, 1.0);
        Microbe m81 = new Microbe("M81", "E.coli", 81, 1.0);
        Microbe d81 = m81.divide();
        check("boundary: divide threshold 79 vs 81",
                !m79.canDivide() && m79.divide() == null
                        && d81 != null && m81.getEnergy() == 40 && d81.getEnergy() == 40);

        PetriDish full = new PetriDish("Full", 1);
        Microbe big = new Microbe("FullM", "E.coli", 90, 1.0);
        full.add(big);
        int addedFull = full.tick();
        check("boundary: full dish loses daughter but halves parent energy",
                addedFull == 0 && big.getEnergy() == 43 && full.getCount() == 1);

        // Invalid cases
        Microbe bad = new Microbe("   ", null, 500, -3.0);
        check("invalid: constructor replaces bad inputs with defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        Microbe s = new Microbe("Valid", "E.coli", 50, 2.0);
        check("invalid: setters reject blank name, NaN and out-of-range size",
                !s.setName("   ") && !s.setSize(Double.NaN) && !s.setSize(10.5)
                        && s.getName().equals("Valid") && s.getSize() == 2.0);

        Microbe dead = new Microbe("D", "E.coli", 1, 1.0);
        boolean eNeg = dead.eat(-10);
        boolean eZero = dead.eat(0);
        dead.live();
        boolean eDead = dead.eat(50);
        check("invalid: eat rejects non-positive food and dead microbe",
                !eNeg && !eZero && !eDead && !dead.isAlive() && dead.getEnergy() == 0);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid: dish defaults bad label/capacity and rejects null/bad index",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10
                        && !badDish.add(null) && badDish.get(-1) == null
                        && badDish.get(0) == null && badDish.strongest() == null
                        && badDish.averageEnergy() == 0.0);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
