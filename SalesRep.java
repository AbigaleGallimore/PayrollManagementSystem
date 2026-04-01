// Name: Abigale Gallimore
// Student ID: 2401010860

public class SalesRep extends StaffMember {

    private double allowance;

    public SalesRep(String firstName, String lastName, String deptNumber,
                    double hoursWorked, double allowance) {
        super(firstName, lastName, deptNumber, hoursWorked);
        this.allowance = allowance;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role        : Sales Representative");
        System.out.println("Allowance   : $" + String.format("%.2f", allowance));
        System.out.println("Salary      : $" + String.format("%.2f", calculateSalary()));
    }

    // SalesRep formula: (hoursWorked * 1500) + allowance
    @Override
    public double calculateSalary() {
        return (hoursWorked * 1500) + allowance;
    }
}