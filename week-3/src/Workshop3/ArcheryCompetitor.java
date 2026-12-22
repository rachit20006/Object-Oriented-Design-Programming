package Workshop3;

public class ArcheryCompetitor extends Competitor{
	
	public ArcheryCompetitor(int id, Name name, String country) {
        super(id, name, country);
    }

    @Override
    public double getOverallScore() {
        return 85;
    }

    public void practiceArchery() {
        System.out.println("Practising archery.");
    }

}
