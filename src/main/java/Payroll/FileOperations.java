package Payroll;

import java.io.IOException;
import java.nio.file.*;

public class FileOperations {

    public static void
    performOperations()

            throws IOException {

        Path folder =

                Paths.get(
                        "PayrollFolder");

        Files.createDirectories(
                folder);

        System.out.println(
                "Directory Created");

        Path file =

                Paths.get(
                        "PayrollFolder"
                                +
                                "/employee.txt");

        Files.createFile(file);

        System.out.println(
                "File Exists : "
                        +
                        Files.exists(
                                file));

        System.out.println(
                "Listing Files");

        Files.list(folder)

                .forEach(
                        System.out
                                ::println);

        Files.delete(file);

        System.out.println(
                "Deleted : "
                        +
                        Files.notExists(
                                file));
    }
}