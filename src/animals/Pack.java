package animals;

import itumulator.world.Location;

import java.util.ArrayList;
import java.util.List;

public class Pack {
    private final List<Wolf> members = new ArrayList<>();
    private Location home;
    private boolean hasHome;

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

    public Location getHome() {
        return home;
    }

    public void setHome(Location home) {
        this.home = home;
        hasHome = true;
    }
}

