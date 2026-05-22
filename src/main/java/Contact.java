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

    public String getFirstName(){

        return firstName;

    }

    public String getLastName(){

        return lastName;

    }

    public String getCity(){

        return city;

    }

    public String getState(){

        return state;

    }

    public String getPhone(){

        return phone;

    }
}