import Payroll.EmployeePayrollData;
import Payroll.EmployeePayrollFileIOService;
import org.junit.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;

public class EmployeePayrollServiceTest {

    @Test
    public void givenEmployees_WhenWrittenToFile_ShouldMatchEntries()
            throws IOException {

        EmployeePayrollData[] employees = {

                new EmployeePayrollData(
                        1,
                        "Jeff Bezos",
                        100000),

                new EmployeePayrollData(
                        2,
                        "Bill Gates",
                        200000),

                new EmployeePayrollData(
                        3,
                        "Mark Zuckerberg",
                        300000)
        };

        EmployeePayrollFileIOService fileService =
                new EmployeePayrollFileIOService();

        fileService.writeData(
                Arrays.asList(
                        employees));

        long entries =
                fileService.countEntries();

        Assert.assertEquals(
                3L,
                entries);
    }

    @Test
    public void givenPayrollFile_WhenRead_ShouldReturnCount()
            throws IOException {

        EmployeePayrollFileIOService fileService =
                new EmployeePayrollFileIOService();

        long entries =
                fileService.countEntries();

        Assert.assertEquals(
                3L,
                entries);
    }

    @Test
    public void givenPayrollFile_WhenPrinted_ShouldWork()
            throws IOException {

        EmployeePayrollFileIOService fileService =
                new EmployeePayrollFileIOService();

        fileService.printData();

        Assert.assertTrue(true);
    }

    @Test
    public void givenPayrollFile_WhenRead_ShouldWork()
            throws IOException {

        EmployeePayrollFileIOService fileService =
                new EmployeePayrollFileIOService();

        fileService.readData();

        Assert.assertTrue(true);
    }
}