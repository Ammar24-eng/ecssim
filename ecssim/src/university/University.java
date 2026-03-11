package university;

import facilities.Facility;
import facilities.buildings.Building;

import java.util.Iterator;
import java.util.Map;

public class University {
    private float budget;
    private Estate estate;
    private int reputation;
    private HumanResource humanResource;


    public University(int funding) {
        this.budget = funding;
        this.estate = new Estate();
        this.reputation = 0;
        this.humanResource = new HumanResource();
    }
public Estate getEstate() {
        return estate;
    }

 public float getBudget() {
        return budget;
    }

    public void setBudget(float budget) {
        this.budget = budget;
    }
    public Facility build(String type, String name) {
        // Calculate cost required for the specific type of facility
        int costForConstruction = 0;
        if (type.equals("Hall")) {
            costForConstruction = 100; // Hall construction expense
        } else if (type.equals("Lab")) {
            costForConstruction = 300; // Lab construction expense
        } else if (type.equals("Theatre")) {
            costForConstruction = 200; // Theatre construction expense
        }

        // Set up a variable to store the facility once built
        Facility newFacility = null;

        // Check if budget suffices for the construction
        if (this.budget >= costForConstruction) {
            newFacility = estate.addFacility(type, name);

            // Deduct the cost from the budget
            this.budget -= costForConstruction;

            // Boost reputation for constructing a new facility
            this.reputation += 100;
        }

        // Provide the newly created facility, or null if not constructed
        return newFacility;
    }
   public Map<Staff, Float> getStaffSalary() {
        return humanResource.getStaffSalary();
    }
public Iterator<Staff> getStaff() {
    // Implement the logic to retrieve the staff iterator from  university.
    // This involves accessing the staff from the HumanResource class or another class.
    // Return the iterator for the set of staff keys.
    // Adjust based on your actual implementation.
    return humanResource.getStaff();
}
    public void upgrade(Building building) throws Exception {
        Facility[] facilities = estate.getFacilities();
        boolean isPartOfUniversity = false;

        for (Facility facility : facilities) {
            if (facility == building) {
                isPartOfUniversity = true;
                break;
            }
        }

        if (!isPartOfUniversity) {
            throw new Exception("Building is not part of the university.");
        }

        int upgradeCost = building.getUpgradeCost();
        if (!(-1 != building.getUpgradeCost())) {
            throw new Exception("Building is already at the maximum level and cannot be upgraded.");
        }

        budget -= upgradeCost;
        building.increaseLevel();
        reputation += 50;
    }


    public int getReputation() {
        return reputation;
    }

    public void setReputation(int reputation) {
        this.reputation = reputation;
    }



    public HumanResource getHumanResource() {
        return humanResource;
    }
public int getNumStudents() {
    // Implement the logic to calculate the total number of students based on  requirements.

    int totalCapacity = estate.getTotalCapacity(); // Assuming estate has a method to get total capacity
    return totalCapacity; // Adjust based on your actual implementation
}
    private int getBuildingCost(Facility facility) {
        if (facility instanceof Building) {
            Building building = (Building) facility;
            return (building.getLevel() == 0) ? building.getUpgradeCost() : 0;

        }
        return 0;
    }

    public static void main(String[] args) {
        University university = new University(600);

        // Test build
        Facility hall = university.build("Hall", "Hall1");
        Facility lab = university.build("Lab", "Lab1");

        // Test upgrade
        try {
            university.upgrade((Building) hall);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test getBudget and getReputation
        System.out.println("Budget: " + university.getBudget() + " ECScoins");
        System.out.println("Reputation: " + university.getReputation() + " points");

        // Test HumanResource
        Staff staff1 = new Staff("Ammar", 98);
        Staff staff2 = new Staff("Sharif", 80);

        university.getHumanResource().addStaff(staff1);
        university.getHumanResource().addStaff(staff2);

        Iterator<Staff> staffIterator = university.getHumanResource().getStaff();
        while (staffIterator.hasNext()) {
            Staff staff = staffIterator.next();
            System.out.println("Staff: " + staff.getName() + ", Skill: " + staff.getSkill() +
                    ", Salary: " + university.getStaffSalary().get(staff));
        }

        System.out.println("Total Salary: " + university.getHumanResource().getTotalSalary() + " ECScoins");
    }



}
