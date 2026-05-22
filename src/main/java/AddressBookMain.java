public class AddressBookMain {

    public static void main(
            String[] args)
            throws Exception{

        AddressBook book =
                new AddressBook();

        book.addContact(

                new Contact(

                        "Shan",

                        "Priyan",

                        "Chennai",

                        "TN",

                        "9790499076"

                )
        );

        book.addContact(

                new Contact(

                        "Sam",

                        "Kumar",

                        "Madurai",

                        "TN",

                        "9876543210"

                )
        );

        AddressBookCSVIO csv =
                new AddressBookCSVIO();

        csv.writeCSV(
                book.getContacts()
        );

        csv.readCSV();

        AddressBookJSONIO json =
                new AddressBookJSONIO();

        json.writeJSON(
                book.getContacts()
        );

        json.readJSON();

    }
}