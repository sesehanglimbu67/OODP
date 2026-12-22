package week3;

public class BeginnerCompetitor extends XXXCompetitor {
    public BeginnerCompetitor(int id, name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 0.9;
    }
}

class IntermediateCompetitor extends XXXCompetitor {
    public IntermediateCompetitor(int id, name name, String country, int[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore();
    }
}

class AdvancedCompetitor extends XXXCompetitor {
    public AdvancedCompetitor(int id, name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.1;
    }

    public void extraTraining() {
        System.out.println(getName() + " is completing extra advanced-level training!");
    }
}