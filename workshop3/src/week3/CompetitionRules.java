package week3;

public class CompetitionRules {
    public static final int MAX_SCORE = 100;

    public final void displayRules() {
        System.out.println("Rule: All competitors must maintain fair play. Max score per round: " + MAX_SCORE);
    }
}

class CustomRules extends CompetitionRules {
  
}