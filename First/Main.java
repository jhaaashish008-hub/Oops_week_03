package First;

public class Main {
	
	public static void main(String[] args) {
		
		//Testing
		Name n1 = new Name("Aashish" , "Jha");
		XXXCompetitor xc = new XXXCompetitor(101,n1,"Begineer","America");
		
		System.out.println(xc.getName().getFirstName());
		System.out.println(n1.getFullName());
		System.out.println(xc.getCountry());
		
		//Updating
		Name n2 = new Name("Pankaj","Shah");
		
		xc.setCountry("India");
		xc.setID(99);
		xc.setLevel("Intermediate");
		xc.setName(n2);
		
		System.out.println(xc.getCountry());
		System.out.println(xc.getLevel());
		System.out.println(xc.getName().getLastName());
		System.out.println(xc.getName().getFirstName());
		System.out.println(n2.getFullName());
		
		xc.setLevel("jfnjfnfdjfdbfjjfj");
		System.out.println(xc.getLevel());
		xc.setLevel("jfnjfnfdjfdbfjjfj");
		System.out.println(xc.getLevel());
		
		
		Name n3 = new Name("K.P" , "Oli");
		 XXXCompetitor c = new AdvancedCompetitor(404,n3,"Advanced","Singapore");
		 System.out.println(c.getOverallScore());
		 
		 
		 
		 xc.getOverallScore(4, 5, 6);
		 System.out.println(xc.getOverallScore(56, 98));

		 

		
		
	
	}

}
