package Payroll;

import java.util.*;
import java.io.IOException;

public class EmployeePayrollService {

    private List<EmployeePayrollData>
            employeeList =
            new ArrayList<>();

    public void readEmployee() {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter Employee ID");

        int id =
                sc.nextInt();

        System.out.println(
                "Enter Employee Name");

        String name =
                sc.next();

        System.out.println(
                "Enter Salary");

        double salary =
                sc.nextDouble();

        employeeList.add(
                new EmployeePayrollData(
                        id,
                        name,
                        salary
                ));
    }

    public void printConsole() {

        System.out.println(
                employeeList);
    }

    public List<EmployeePayrollData>
    getEmployeeList() {

        return employeeList;
    }
}