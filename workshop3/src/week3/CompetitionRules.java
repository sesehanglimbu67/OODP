package week3;

public class CompetitionRules {
    public static final int MAX_SCORE = 100;

    // final method cannot be overridden by subclasses
    public final void displayRules() {
        System.out.println("Rule: All competitors must maintain fair play. Max score per round: " + MAX_SCORE);
    }
}

class CustomRules extends CompetitionRules {
    /*
     * Attempting to override displayRules() causes a COMPILATION ERROR:
     * "Cannot override the final method from CompetitionRules"
     *
     * @Override
     * public void displayRules() {
     *     System.out.println("New rules!");
     * }
     */
}