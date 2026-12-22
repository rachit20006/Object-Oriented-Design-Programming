package Workshop3;

public class ShootingCompetitor extends Competitor {
	
	public ShootingCompetitor(int id, Name name, String country) {
        super(id, name, country);
    }

    @Override
    public double getOverallScore() {
        return 80;
    }

    public void showShootingDetails() {
        System.out.println("Shooting competitor selected.");
    }

}
