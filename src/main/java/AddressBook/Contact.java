package AddressBook;

public class Contact {

    private String firstName;
    private String lastName;
    private String city;
    private String state;
    private String phone;

    public Contact(
            String firstName,
            String lastName,
            String city,
            String state,
            String phone){

        this.firstName=firstName;
        this.lastName=lastName;
        this.city=city;
        this.state=state;
        this.phone=phone;
    }

    @Override
    public String toString(){

        return firstName+","
                +lastName+","
                +city+","
                +state+","
                +phone;

    }
}