package Eleven;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Upcasting
        Competitor c = new AdvancedCompetitor();

        // Downcasting
        ((AdvancedCompetitor) c).extraTraining();

    }
}
