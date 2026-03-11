package facilities.buildings;

import facilities.Facility;

public class Lab extends Facility implements Building {
    private int level;

    public Lab(String name) {
        super(name);
        this.level = 1;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void increaseLevel() {
        if (level < 5) { // Maximum level for Lab is 5
            level++;
        }
    }

    @Override
    public int getUpgradeCost() {
        return (level <= 4) ? 300 * (level + 1) : -1;
    }

    @Override
    public int getCapacity() {
        return 5 * (int) Math.pow(2, level - 1);
    }
}
