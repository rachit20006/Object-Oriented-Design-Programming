package Workshop3;

public class Competitor {
	
	protected int competitorID;
    protected Name name;
    protected String country;
    
    public Competitor(int id, Name name, String country) {
        this.competitorID = id;
        this.name = name;
        this.country = country;
    }

    public double getOverallScore() {
        return 0;
    }
    public String getFullDetails() {
        return "ID: " + competitorID +
               ", Name: " + name +
               ", Country: " + country +
               ", Score: " + getOverallScore();
    }

}
