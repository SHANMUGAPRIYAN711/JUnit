package AddressBook;

import java.io.*;
import java.util.List;

public class AddressBookFileIO {

    public void writeData(
            List<Contact> contacts)
            throws IOException {

        BufferedWriter writer =
                new BufferedWriter(
                        new FileWriter(
                                "contacts.txt"
                        ));

        for(Contact c:contacts){

            writer.write(
                    c.toString()
            );

            writer.newLine();

        }

        writer.close();

    }

    public void readData()
            throws IOException {

        BufferedReader reader=
                new BufferedReader(
                        new FileReader(
                                "contacts.txt"
                        ));

        String line;

        while(
                (line=
                        reader.readLine())
                        != null){

            System.out.println(
                    line
            );
        }

        reader.close();
    }
}