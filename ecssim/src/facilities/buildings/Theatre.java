package facilities.buildings;

import facilities.Facility;

public class Theatre extends Facility implements Building {
    private int level;

    public Theatre(String name) {
        super(name);
        this.level = 1;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void increaseLevel() {
        if (level < 6) { // Maximum level for Theatre is 4
            level++;
        }
    }

    @Override
    public int getUpgradeCost() {
        return (level < 6) ? 200 * (level + 1) : -1;
    }

    @Override
    public int getCapacity() {
        return 10 * (int) Math.pow(2, level - 1);
    }
}
