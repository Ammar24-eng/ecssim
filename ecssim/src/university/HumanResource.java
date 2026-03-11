package university;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HumanResource {




        private HashMap<Staff, Float> staffSalary;

    public HumanResource() {
            this.staffSalary = new HashMap<>();
        }

        public void addStaff (Staff staff){
            float salary = (float) (0.095 + Math.random() * 0.01) * staff.getSkill();
            staffSalary.put(staff, salary);
        }

        public Iterator<Staff> getStaff () {
            return staffSalary.keySet().iterator();
        }

        public float getTotalSalary () {
            float totalSalary = 0;
            for (Float salary : staffSalary.values()) {
                totalSalary += salary;
            }
            return totalSalary;
        }

        public Map<Staff, Float> getStaffSalary () {
            return new HashMap<>(staffSalary);
        }


}
