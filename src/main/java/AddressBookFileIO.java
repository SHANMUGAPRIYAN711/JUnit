import java.io.*;

import java.util.List;

public class AddressBookFileIO {

    public void writeFile(
            List<Contact> contacts)
            throws Exception{

        BufferedWriter writer =
                new BufferedWriter(
                        new FileWriter(
                                "contacts.txt"
                        ));

        for(Contact c:
                contacts){

            writer.write(
                    c.getFirstName()
                            +","
                            +c.getLastName()
            );

            writer.newLine();

        }

        writer.close();
    }

}