package week3;

public class XXXCompetitor {
    // Final field: cannot be changed after object creation
    private final int competitorID;
    private name name;
    private String level;
    private String country;
    private int[] scores;

    public XXXCompetitor(int competitorID, name name, String level, String country, int[] scores) {
        if (competitorID < 0) {
            throw new IllegalArgumentException("Competitor ID cannot be negative.");
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    // Getters
    public int getCompetitorID() {
        return competitorID;
    }

    public name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public int[] getScores() {
        return scores;
    }

    // Setters with Validation
    public void setName(name name) {
        this.name = name;
    }

    public void setLevel(String level) {
        if (level.equalsIgnoreCase("Beginner") ||
            level.equalsIgnoreCase("Intermediate") ||
            level.equalsIgnoreCase("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid level: " + level +
                ". Allowed values: Beginner, Intermediate, Advanced.");
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setScores(int[] scores) {
        this.scores = scores;
    }

    // Base getOverallScore() - Simple average of scores
    public double getOverallScore() {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    // Overloaded getOverallScore() - Weighted average based on level
    public double getOverallScore(boolean applyWeight) {
        double avg = getOverallScore();
        if (!applyWeight) {
            return avg;
        }
        switch (level.toLowerCase()) {
            case "beginner":
                return avg * 0.8;
            case "intermediate":
                return avg * 1.0;
            case "advanced":
                return avg * 1.2;
            default:
                return avg;
        }
    }

    public String getFullDetails() {
        return "ID: " + competitorID + " | Name: " + name + " | Level: " + level +
               " | Country: " + country + " | Score: " + String.format("%.2f", getOverallScore());
    }
}