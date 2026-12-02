import java.util.ArrayList;


public class PlayerList
{
    private ArrayList<Player> PL;
    public PlayerList()
    {
        this.PL = new ArrayList<Player>();
    }
    public void addPlayer(Player p)
    {
        this.PL.add(p);
    }
    public ArrayList<Player> getPlayerList()
    {
        return this.PL;
    }
}