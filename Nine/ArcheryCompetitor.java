package Nine;

public class ArcheryCompetitor extends Competitor{
	
	@Override
	public double getOverallScore() {

	    return 45.34;
	}
	
	public void displayGame() {
		System.out.println("Archery Competition");
	}
	
	@Override
    public void getFullDetails() {
        System.out.println("Archery Competitor Details");
    }

}
