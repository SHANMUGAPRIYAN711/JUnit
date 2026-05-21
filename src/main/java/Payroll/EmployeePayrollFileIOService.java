package Payroll;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class EmployeePayrollFileIOService {

    private static final String
            FILE_NAME =
            "payroll.txt";

    public void writeData(
            List<EmployeePayrollData>
                    employeeList)

            throws IOException {

        StringBuilder builder =
                new StringBuilder();

        for (
                EmployeePayrollData emp
                : employeeList) {

            builder.append(emp)
                    .append("\n");
        }

        Files.write(
                Paths.get(FILE_NAME),

                builder.toString()
                        .getBytes());
    }

    public void printData()
            throws IOException {

        System.out.println(
                "Employee Payroll");

        Files.lines(
                        Paths.get(FILE_NAME))

                .forEach(
                        System.out
                                ::println);
    }

    public long countEntries()
            throws IOException {

        return Files.lines(
                        Paths.get(FILE_NAME))

                .count();
    }

    public void readData()
            throws IOException {

        Files.lines(
                        Paths.get(FILE_NAME))

                .forEach(
                        System.out
                                ::println);
    }
}