package aggregationpackage;

public class aggregationRunner {

    public static void main(String[] args) {

        Player p1 = new Player("Virat");
        Team t1 = new Team("India",p1); //aggregation

        t1.show();
        p1.show(); //Player exist without even after Team
    }
}
