package player;

import java.io.Serializable;
import java.util.*;
import units.Unit;
import buildings.Building;
import resources.Resources;

public class Player implements Serializable {

    private Resources resources;
    private List<Unit> units = new ArrayList<>();
    private List<Building> buildings = new ArrayList<>();

    public Player(Resources r) {
        this.resources = r;
    }

    public Resources getResources() { return resources; }
    public List<Unit> getUnits() { return units; }
    public List<Building> getBuildings() { return buildings; }

    public void addUnit(Unit u) { units.add(u); }
    public void addBuilding(Building b) { buildings.add(b); }
}