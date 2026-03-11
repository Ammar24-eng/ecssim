package university;

import facilities.Facility;
import facilities.buildings.Building;

import java.util.ArrayList;

public class Estate {
    private ArrayList<Facility> facilities;
 private int totalCapacity;  // Assuming this is the property representing total capacity
    public Estate() {
        this.facilities = new ArrayList<>();
    }

    public Facility[] getFacilities() {
        return facilities.toArray(new Facility[0]);
    }

    public Facility addFacility(String type, String name) {
        Facility newFacility = createFacility(type, name);
        if (newFacility != null) {
            facilities.add(newFacility);
        }
        return newFacility;
    }
public int getTotalCapacity() {
        return totalCapacity;
    }
    private Facility createFacility(String type, String name) {
        switch (type) {
            case "Hall":
                return new facilities.buildings.Hall(name);
            case "Lab":
                return new facilities.buildings.Lab(name);
            case "Theatre":
                return new facilities.buildings.Theatre(name);
            default:
                return null; // Unknown facility type
        }
    }

    public float getMaintenanceCost() {
        float totalMaintenanceCost = 0;
        for (Facility facility : facilities) {
            if (facility instanceof Building) {
                Building building = (Building) facility;
                totalMaintenanceCost += 0.1 * building.getCapacity();
            }
        }
        return totalMaintenanceCost;
    }

    public int getNumberOfStudents() {
        int totalCapacityHalls = 0;
        int totalCapacityLabs = 0;
        int totalCapacityTheatres = 0;

        for (Facility facility : facilities) {
            if (facility instanceof Building) {
                Building building = (Building) facility;
                if (facility instanceof facilities.buildings.Hall) {
                    totalCapacityHalls += building.getCapacity();
                } else if (facility instanceof facilities.buildings.Lab) {
                    totalCapacityLabs += building.getCapacity();
                } else if (facility instanceof facilities.buildings.Theatre) {
                    totalCapacityTheatres += building.getCapacity();
                }
            }
        }

        return Math.min(totalCapacityHalls, Math.min(totalCapacityLabs, totalCapacityTheatres));
    }

    public static void main(String[] args) {
        Estate estate = new Estate();

        // Test addFacility
        estate.addFacility("Hall", "Hall1");
        estate.addFacility("Lab", "Lab1");
        estate.addFacility("Theatre", "Theatre1");

        // Test getFacilities
        Facility[] facilities = estate.getFacilities();
        System.out.println("Facilities:");
        for (Facility facility : facilities) {
            System.out.println(facility.getName());
        }

        // Test getMaintenanceCost
        System.out.println("Maintenance Cost: " + estate.getMaintenanceCost() + " ECScoins");

        // Test getNumberOfStudents
        System.out.println("Number of Students: " + estate.getNumberOfStudents());
    }
}
