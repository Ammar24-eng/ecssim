package university;

public class Staff {
    private String name;
    private int skill;
    private int yearsOfTeaching;
    private int stamina;

    public Staff(String name, int skill) {
       // this.name = name;
       // this.skill = Math.min(100, Math.max(0, skill));
        //this.yearsOfTeaching = 0;
       // this.stamina = 100;

         this.name = name;
        this.skill = skill;
        this.yearsOfTeaching = 0;
        this.stamina = 100;
    }
public int getYearsOfTeaching() {
        return yearsOfTeaching;
    }
 public int getStamina() {
        return stamina;
    }
    public int instruct(int numberOfStudents) {
        int reputation = (100 * skill) / (100 + numberOfStudents);
        skill = Math.min(100, skill + 1);
        int staminaDecrease = (int) Math.ceil(numberOfStudents / (20.0 + skill) * 20);
        stamina = Math.max(0, stamina - staminaDecrease);
        return reputation;
    }

    public void replenishStamina() {
        stamina = Math.min(100, stamina + 20);
    }

    public void increaseYearsOfTeaching() {
        yearsOfTeaching++;
    }

    public String getName() {
        return name;
    }

    public int getSkill() {
        return skill;
    }


}
