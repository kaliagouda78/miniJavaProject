package empolyee_management;

public class Address {
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private static String country = "INDIA";

    public Address(String street, String city, String state, String zipCode) {
        if (zipCode.length() == 5) {
            this.street = street;
            this.city = city;
            this.state = state;
            this.zipCode = zipCode;
        } else {
            System.err.println("Enter valid zip number");
            System.exit(0);
        }
    }

    @Override
    public String toString() {
        return "Address [street=" + street + ", city=" + city + ", state=" + state +
               ", zipCode=" + zipCode + ", country=" + country + "]";
    }
}
