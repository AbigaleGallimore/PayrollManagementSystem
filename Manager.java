// Name: Abigale Gallimore
// Student ID: 2401010860

public class Manager extends StaffMember {

    private double bonus;

    public Manager(String firstName, String lastName, String deptNumber,
                   double hoursWorked, double bonus) {
        super(firstName, lastName, deptNumber, hoursWorked);
        this.bonus = bonus;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role        : Manager");
        System.out.println("Bonus       : $" + String.format("%.2f", bonus));
        System.out.println("Salary      : $" + String.format("%.2f", calculateSalary()));
    }

    @Override
    public double calculateSalary() {
        return (hoursWorked * 2500) + bonus;
    }
}
