import com.opencsv.CSVWriter;

import com.opencsv.CSVReader;

import java.io.*;

import java.util.List;

public class AddressBookCSVIO {

    public void writeCSV(
            List<Contact> contacts)
            throws Exception{

        CSVWriter writer =
                new CSVWriter(
                        new FileWriter(
                                "contacts.csv"
                        ));

        for(Contact c:
                contacts){

            String[] data = {

                    c.getFirstName(),

                    c.getLastName(),

                    c.getCity(),

                    c.getState(),

                    c.getPhone()

            };

            writer.writeNext(
                    data
            );
        }

        writer.close();

    }

    public void readCSV()
            throws Exception{

        CSVReader reader =
                new CSVReader(
                        new FileReader(
                                "contacts.csv"
                        ));

        String[] line;

        while(
                (line=
                        reader.readNext())
                        != null){

            System.out.println(
                    String.join(
                            ",",
                            line
                    )
            );
        }

        reader.close();
    }
}