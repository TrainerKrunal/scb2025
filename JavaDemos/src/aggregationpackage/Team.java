package aggregationpackage;

public class Team {

    String teamName;
    Player objPlayer; //aggregated object

    Team(String teamname, Player player){
        this.teamName = teamname;
        this.objPlayer = player;

    }

    void show(){
        System.out.println("Team:" + teamName);
        objPlayer.show();
    }
}
