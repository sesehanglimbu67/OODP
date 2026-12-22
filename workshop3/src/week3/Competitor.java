package week3;

public class Competitor {
    private final int id;
    private final name name;
    private final String country;
    private final int[] scores;

    public Competitor(int id, name name, String country, int[] scores) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.scores = scores;
    }

    public int getId() { return id; }
    public name getName() { return name; }
    public String getCountry() { return country; }

    public double getOverallScore() {
        if (scores == null || scores.length == 0) return 0.0;
        double sum = 0;
        for (int s : scores) sum += s;
        return sum / scores.length;
    }

    public String getFullDetails() {
        return "Competitor #" + id + " (" + name + ", " + country + ") - Overall Score: "
               + String.format("%.2f", getOverallScore());
    }
}

class ArcheryCompetitor extends Competitor {
    private final String bowType;

    public ArcheryCompetitor(int id, name name, String country, int[] scores, String bowType) {
        super(id, name, country, scores);
        this.bowType = bowType;
    }

    @Override
    public double getOverallScore() {
        // Archery adds 2 points for wind compensation
        return super.getOverallScore() + 2.0;
    }

    // Child-specific method
    public String getBowType() {
        return bowType;
    }
}

class EsportsCompetitor extends Competitor {
    private final String gamePlayed;

    public EsportsCompetitor(int id, name name, String country, int[] scores, String gamePlayed) {
        super(id, name, country, scores);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.05;
    }

    // Child-specific method
    public String getGamePlayed() {
        return gamePlayed;
    }
}

class ShootingCompetitor extends Competitor {
    private final double caliber;

    public ShootingCompetitor(int id, name name, String country, int[] scores, double caliber) {
        super(id, name, country, scores);
        this.caliber = caliber;
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.02;
    }

    // Child-specific method
    public double getCaliber() {
        return caliber;
    }
}