package facilities.buildings;

import facilities.Facility;

public class Hall extends Facility implements Building {
    private int level;

    public Hall(String name) {
        super(name);
        this.level = 1;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void increaseLevel() {
        if (level <= 4) { // Maximum level for Hall is 4
            level++;
        }
    }

    @Override
    public int getUpgradeCost() {
        return (level < 4) ? 100 * (level + 1) : -1;
    }

    @Override
    public int getCapacity() {
        return 6 * (int) Math.pow(2, level - 1);
    }
}
