
package Workshop3;

public class XXXCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public XXXCompetitor(int competitorID, Name name,
                         String level, String country) {

        this.competitorID = (competitorID >= 0) ? competitorID :
            throwError();

        this.name = name;
        setLevel(level);
        this.country = country;
    }

    private int throwError() {
        throw new IllegalArgumentException("ID cannot be negative");
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        this.level = level.equals("Beginner") ? level :
                     level.equals("Intermediate") ? level :
                     level.equals("Advanced") ? level :
                     invalidLevel();
    }

    private String invalidLevel() {
        throw new IllegalArgumentException("Invalid Level!");
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 0;
    }

    public double getOverallScore(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3.0;
    }

    public double getOverallScore(double s1, double s2,
                                  double s3, double w1,
                                  double w2, double w3) {

        return (s1 * w1 + s2 * w2 + s3 * w3)
                / (w1 + w2 + w3);
    }

    public void displayDetails() {
        System.out.println("ID: " + competitorID);
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
    }
}
