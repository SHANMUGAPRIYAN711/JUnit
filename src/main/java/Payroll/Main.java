package Payroll;

public class Main {

    public static void
    main(String[] args)

            throws Exception {

        EmployeePayrollService
                service =

                new EmployeePayrollService();

        EmployeePayrollFileIOService
                fileService =

                new EmployeePayrollFileIOService();

        service.readEmployee();

        service.printConsole();

        FileOperations
                .performOperations();

        fileService.writeData(

                service
                        .getEmployeeList());

        fileService.printData();

        System.out.println(

                "Entries : "

                        +

                        fileService
                                .countEntries()
        );

        fileService.readData();

        payroll.WatchServiceExample
                .watch();
    }
}