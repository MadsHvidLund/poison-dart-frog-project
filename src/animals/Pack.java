package animals;

import itumulator.world.Location;

import java.util.ArrayList;
import java.util.List;

/**
 * Holder styr på hvilke ulve der er med og hvor flokkens hule ligger.
 * Den første ulv i listen er flokkens leder.
 */
public class Pack {
    private final List<Wolf> members = new ArrayList<>();
    private Location home;
    private boolean hasHome;

    /** Sætter en ulv ind i flokken og husker på ulven at den hører til denne flok. */
    public void add(Wolf wolf) {
        members.add(wolf);
        wolf.pack = this;
    }
    public void remove(Wolf wolf){
        members.remove(wolf);
    }
    public List<Wolf> getMembers() {
        return members;
    }

    /** Giver feltet hvor flokkens hule ligger, eller null hvis flokken ikke har en hule endnu. */
    public Location getHome() {
        return home;
    }

    public void setHome(Location home) {
        this.home = home;
        hasHome = true;
    }
}

