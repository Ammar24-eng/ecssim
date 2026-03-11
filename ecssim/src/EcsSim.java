import facilities.Facility;
import facilities.buildings.Building;
import university.Staff;
import university.University;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EcsSim {
    private University university;
    private List<Staff> staffMarket;

    public EcsSim(int initialBudget, int initialStaffInMarket) {
        this.university = new University(initialBudget);
        this.staffMarket = generateStaffMarket(initialStaffInMarket);
    }

    private List<Staff> generateStaffMarket(int numberOfStaff) {
        List<Staff> staffList = new ArrayList<>();
        for (int i = 0; i < numberOfStaff; i++) {
            Staff staff = new Staff("Staff" + i, (int) (Math.random() * 80) + 20);
            staffList.add(staff);
        }
        return staffList;
    }

    public void simulate() {
        // 1. At the beginning of the year
        int totalCapacity = university.getEstate().getNumberOfStudents();
        int currentStudents = Math.min(totalCapacity, university.getEstate().getTotalCapacity());

        // a) Build or upgrade facilities
        // Implement  logic for building or upgrading facilities based on currentStudents
        // Be sure to check the budget and avoid putting it into negative

        // b) Increasing budget based on the number of students
        float budgetIncrease = currentStudents * 10; // Each student contributes 10 ECScoins
        university.setBudget(university.getBudget() + budgetIncrease);

        // c) Hiring additional staff
        List<Staff> hiredStaff = hireStaff(currentStudents);
        staffMarket.removeAll(hiredStaff);

        // 2. During the year, allocating staff to instruct students
        for (Staff staff : hiredStaff) {
            int reputationPoints = staff.instruct(currentStudents);
            university.setReputation(university.getReputation() + reputationPoints);
        }

        // 3. At the end of the year
        // a) Paying estate maintenance cost
        float maintenanceCost = university.getEstate().getMaintenanceCost();
        university.setBudget(university.getBudget() - maintenanceCost);

        // b) Paying staff salary
        float totalSalary = university.getHumanResource().getTotalSalary();
        university.setBudget(university.getBudget() - totalSalary);

        // c) Increasing years of teaching for all employed staff
        increaseYearsOfTeaching(university.getHumanResource().getStaff());

        // d) Deducting reputation for uninstructed students
        int uninstructedStudents = totalCapacity - currentStudents;
        university.setReputation(university.getReputation() - uninstructedStudents);

        // e) Allow staff to leave based on years of teaching and stamina
        allowStaffToLeave(university.getHumanResource().getStaff());

        // f) Replenish stamina for remaining employed staff
        replenishStamina(university.getHumanResource().getStaff());
    }

    public void simulate(int years) {
        for (int i = 0; i < years; i++) {
            simulate();
            // Pause for half a second between rounds
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private List<Staff> hireStaff(int numberOfStudents) {
        // Implement  logic for hiring staff based on numberOfStudents
        // checking the budget and removing hired staff from the market
        // Placeholder implementation
        List<Staff> hiredStaff = new ArrayList<>();
        Iterator<Staff> iterator = staffMarket.iterator();
        while (iterator.hasNext()) {
            Staff staff = iterator.next();
            hiredStaff.add(staff);
            iterator.remove();
            // Consider budget constraints and other conditions for hiring
        }
        return hiredStaff;
    }

    private void increaseYearsOfTeaching(Iterator<Staff> staffIterator) {
        // Implement  logic for increasing years of teaching for all employed staff
        // Placeholder implementation
        while (staffIterator.hasNext()) {
            Staff staff = staffIterator.next();
            staff.increaseYearsOfTeaching();
        }
    }

    private void allowStaffToLeave(Iterator<Staff> staffIterator) {
        // Implement  logic for allowing staff to leave based on years of teaching and stamina
        // Placeholder implementation
        while (staffIterator.hasNext()) {
            Staff staff = staffIterator.next();
            if (staff.getYearsOfTeaching() >= 30 || Math.random() > staff.getStamina() / 100.0) {
                staffIterator.remove();
            }
        }
    }

    private void replenishStamina(Iterator<Staff> staffIterator) {
        // Implement logic for replenishing stamina for remaining employed staff
        // Placeholder implementation
        while (staffIterator.hasNext()) {
            Staff staff = staffIterator.next();
            staff.replenishStamina();
        }
    }

  public static void main(String[] args) {
    if (args.length != 3) {
      // System.out.println("Usage: java EcsSim <staff_file> <initial_funding> <simulation_years>");
       // System.exit(1);
    }

   //String staffFilePath = args[0];
   // int initialFunding = Integer.parseInt(args[1]);
    //int simulationYears = Integer.parseInt(args[2]);
    
   String staffFilePath = "staff.txt";
   int initialFunding =2000;
   int simulationYears = 50;
    


    try {
        List<Staff> staffList = StaffReader.readStaffFile(staffFilePath);


        // Initialize and run the simulation directly in EcsSim
        University university = new University(initialFunding);
        EcsSim ecsSim = new EcsSim(initialFunding , simulationYears); // Replace param1, param2 with actual parameters
        ecsSim.runSimulation(university, staffList, simulationYears);
    } catch (IOException e) {
        System.out.println("Error reading staff configuration file: " + e.getMessage());
        System.exit(1);
    }
}

    // Add the simulation logic directly in EcsSim
   private void runSimulation(University university, List<Staff> staffList, int years) {
    for (int year = 1; year <= years; year++) {
        System.out.println("Year " + year + " Simulation:");

         // Test build
        Facility hall = university.build("Hall", "Hall"+year);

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
        Staff staff1 = new Staff("Ammar", 80);
        Staff staff2 = new Staff("Sharif", 90);

        university.getHumanResource().addStaff(staff1);
        university.getHumanResource().addStaff(staff2);

        // Simulate staff evaluation for each year
        for (Staff staff : staffList) {
            System.out.println("Evaluating " + staff.getName() + " for Year " + year + ":");

            // logic for staff evaluation goes here...
            // Example: Check years of teaching and make decisions based on it
            if (staff.getYearsOfTeaching() >= 5) {
                System.out.println(staff.getName() + " has been teaching for 5 or more years.");
                // Implement additional logic or actions based on years of teaching
            }

            // Performing other operations or calculations based on staff properties
            // Replenishing stamina
            staff.replenishStamina();

            // Increasing years of teaching
            staff.increaseYearsOfTeaching();
        }

        // Displaying total salary for the year
        System.out.println("Total Salary for Year " + year + ": " +
                university.getHumanResource().getTotalSalary() + " ECScoins");

        // Add a delay or pause between years if needed /* extension 1
        try {
            Thread.sleep(1000); //  adjust the sleep time as needed
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

    // Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
    public class Main {
        public static void main(String[] args) {
            // Press Alt+Enter with your caret at the highlighted text to see how
            // IntelliJ IDEA suggests fixing it.
            System.out.printf("Hello and welcome!");

            // Press Shift+F10 or click the green arrow button in the gutter to run the code.
            for (int i = 1; i <= 134; i++) {

                // Press Shift+F9 to start debugging your code. We have set one breakpoint
                // for you, but you can always add more by pressing Ctrl+F8.
                System.out.println("i = " + i);
            }
        }
    }

}
