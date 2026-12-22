package week3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. ENCAPSULATION & VALIDATION ===");
        name n1 = new name("Aarav", "Sharma");
        XXXCompetitor comp = new XXXCompetitor(101, n1, "Intermediate", "Nepal", new int[]{80, 85, 90});
        System.out.println(comp.getFullDetails());

        // Update allowed fields
        comp.setCountry("India");
        comp.setLevel("Advanced");
        System.out.println("After updating allowed fields: " + comp.getFullDetails());

        // Validation test: invalid level
        try {
            comp.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected level error: " + e.getMessage());
        }

        // Validation test: negative ID
        try {
            new XXXCompetitor(-5, n1, "Beginner", "Nepal", new int[]{70, 75});
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected ID error: " + e.getMessage());
        }

        System.out.println("\n=== 2. IMMUTABLE OBJECTS ===");
        name immutableName = new name("Sita", "Gurung");
        System.out.println("Created Name: " + immutableName.getFullName());

        System.out.println("\n=== 3. POLYMORPHISM (OVERRIDING & OVERLOADING) ===");
        XXXCompetitor c = new AdvancedCompetitor(102, new name("Rohan", "Thapa"), "Nepal", new int[]{80, 90, 85});
        System.out.println("Runtime Polymorphism (Advanced override): " + String.format("%.2f", c.getOverallScore()));
        System.out.println("Overloaded (no weight): " + String.format("%.2f", c.getOverallScore(false)));
        System.out.println("Overloaded (weighted for Advanced): " + String.format("%.2f", c.getOverallScore(true)));

        System.out.println("\n=== 4. STATIC & FINAL ===");
        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        System.out.println("\n=== 5. UPCASTING & DOWNCASTING (XXXCompetitor) ===");
        ((AdvancedCompetitor) c).extraTraining();

        System.out.println("\n=== 6. UPCASTING (Task 9: Competitor & ArcheryCompetitor) ===");
        Competitor archRef = new ArcheryCompetitor(201, new name("Maya", "Rai"), "Nepal", new int[]{9, 10, 8}, "Recurve");
        System.out.println("Upcast Archery getOverallScore(): " + String.format("%.2f", archRef.getOverallScore()));

        System.out.println("\n=== 7. UPCASTING LIST (Task 10) ===");
        Competitor c1 = new ArcheryCompetitor(202, new name("Kiran", "Lama"), "Nepal", new int[]{9, 9, 10}, "Compound");
        Competitor c2 = new EsportsCompetitor(203, new name("Nisha", "KC"), "Nepal", new int[]{88, 92, 95}, "Valorant");
        Competitor c3 = new ShootingCompetitor(204, new name("Bikash", "Magar"), "Nepal", new int[]{95, 94, 96}, 0.22);

        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(c1);
        competitors.add(c2);
        competitors.add(c3);

        for (Competitor item : competitors) {
            System.out.println(item.getFullDetails());
        }

        System.out.println("\n=== 8. SAFE DOWNCASTING WITH instanceof (Tasks 12 & 13) ===");
        for (Competitor item : competitors) {
            if (item instanceof ArcheryCompetitor) {
                ArcheryCompetitor a = (ArcheryCompetitor) item;
                System.out.println(a.getName() + " uses a " + a.getBowType() + " bow.");
            } else if (item instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) item;
                System.out.println(e.getName() + " plays " + e.getGamePlayed() + ".");
            } else if (item instanceof ShootingCompetitor) {
                ShootingCompetitor s = (ShootingCompetitor) item;
                System.out.println(s.getName() + " shoots with caliber " + s.getCaliber() + ".");
            }
        }

        System.out.println("\n=== 9. INVALID DOWNCASTING & ClassCastException (Task 14) ===");
        Competitor actuallyArchery = new ArcheryCompetitor(205, new name("Dev", "Joshi"), "Nepal", new int[]{8, 9, 9}, "Longbow");
        try {
            EsportsCompetitor wrongCast = (EsportsCompetitor) actuallyArchery;
            System.out.println(wrongCast.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: " + e.getMessage());
        }
    }
}