// Name: Abigale Gallimore
// Student ID: 2401010860

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Payroll {

    public static void main(String[] args) {

        System.out.println("========== PAYROLL SYSTEM ==========");
        System.out.println(">>> Polymorphism Demo (Manager & SalesRep via StaffMember reference)");

        StaffMember emp1 = new Manager("Alice", "Brown",  "MGT-01", 160, 5000.00);
        StaffMember emp2 = new SalesRep("Bob",   "Clarke", "SLS-01", 140, 3000.00);

        emp1.display();
        emp2.display();

        System.out.println("\n>>> Sales Representatives List");

        ArrayList<SalesRep> salesTeam = new ArrayList<>();
        salesTeam.add(new SalesRep("Carol",  "Davis",   "SLS-02", 150, 2500.00));
        salesTeam.add(new SalesRep("Daniel", "Evans",   "SLS-03", 130, 2800.00));
        salesTeam.add(new SalesRep("Emma",   "Foster",  "SLS-04", 145, 3100.00));
        salesTeam.add(new SalesRep("Frank",  "Garcia",  "SLS-05", 160, 2200.00));
        salesTeam.add(new SalesRep("Grace",  "Harris",  "SLS-06", 155, 2700.00));

        for (SalesRep rep : salesTeam) {
            rep.display();
            System.out.println("Calculated Salary: $" + String.format("%.2f", rep.calculateSalary()));
        }

        generatePaystubs(emp1, emp2, salesTeam);
    }

    private static void generatePaystubs(StaffMember manager,
                                         StaffMember singleRep,
                                         ArrayList<SalesRep> salesTeam) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Paystubs.txt"))) {

            writer.println("============================================================");
            writer.println("               COMPANY PAYROLL PAYSTUBS                    ");
            writer.println("============================================================");
            writer.println();

            int idCounter = 1001;

            idCounter = writePaystub(writer, manager,   idCounter);
            idCounter = writePaystub(writer, singleRep, idCounter);

            for (SalesRep rep : salesTeam) {
                idCounter = writePaystub(writer, rep, idCounter);
            }

            writer.println("============================================================");
            writer.println("                    END OF PAYSTUBS                        ");
            writer.println("============================================================");

            System.out.println("\nPaystubs.txt generated successfully.");

        } catch (IOException e) {
            System.err.println("Error writing Paystubs.txt: " + e.getMessage());
        }
    }

    private static int writePaystub(PrintWriter writer, StaffMember emp, int id) {
        writer.println("------------------------------------------------------------");
        writer.println("Employee Name  : " + emp.firstName + " " + emp.lastName);
        writer.println("Employee ID    : EMP-" + id);
        writer.println("Department     : " + emp.deptNumber);
        writer.println("Hours Worked   : " + emp.hoursWorked);
        writer.println("Final Salary   : $" + String.format("%.2f", emp.calculateSalary()));
        writer.println();
        return id + 1;
    }
}
