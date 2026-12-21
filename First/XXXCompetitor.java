package First;

public class XXXCompetitor {
	
	private int competitorID;
	private Name name;
	private String level;
	private String country;
	
	public XXXCompetitor(int competitorID, Name name, String level, String country) {
		this.competitorID = competitorID;
		this.country = country;
		this.level = level;
		this.name = name;
	}
	
	public void setID(int competitorID) {
		if(competitorID >= 0) {
			this.competitorID = competitorID;
		}else {
			System.out.println("Invalid ID");
		}
		
	}
	public void setName(Name name) {
		this.name = name;
	}
	public void setLevel(String level) {
		if((level.equals("Beginner")) || (level.equals("Intermediate")) || (level.equals("Advanced"))) {
		this.level = level;
		}else {
			System.out.println("Invalid level");
		}
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	
	public int getID() {
		return this.competitorID;
	}
	public Name getName() {
		return name;
	}
	public String getLevel() {
		return level;
	}
	public String getCountry() {
		return country;
	}
	
	public double getOverallScore(){
		return 65.88;
	}
	public double getOverallScore(int a, int b){
		return (a+b)/2;
	}
	public void getOverallScore(int a,int b, int c) {

	    System.out.println("calculates weighted average");
	}

}
