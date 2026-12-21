package Nine;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Competitor ac = new ArcheryCompetitor();
        Competitor ec = new EsportsCompetitor();
        Competitor sc = new ShootingCompetitor();

        ArrayList<Competitor> list = new ArrayList<>();

        list.add(ac);
        list.add(ec);
        list.add(sc);

        for (Competitor c : list) {
            c.getFullDetails();
        }

    }
}
