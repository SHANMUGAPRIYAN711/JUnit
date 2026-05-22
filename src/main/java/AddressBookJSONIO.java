import com.google.gson.Gson;

import java.io.*;

import java.util.List;

public class AddressBookJSONIO {

    Gson gson =
            new Gson();

    public void writeJSON(
            List<Contact> contacts)
            throws Exception{

        FileWriter writer =
                new FileWriter(
                        "contacts.json"
                );

        gson.toJson(
                contacts,
                writer
        );

        writer.close();

    }

    public void readJSON()
            throws Exception{

        FileReader reader =
                new FileReader(
                        "contacts.json"
                );

        Contact[] contacts =
                gson.fromJson(
                        reader,
                        Contact[].class
                );

        for(Contact c:
                contacts){

            System.out.println(
                    c.getFirstName()
            );
        }

        reader.close();

    }
}