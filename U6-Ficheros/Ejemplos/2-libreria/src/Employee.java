import java.util.ArrayList;
import java.util.List;

public class Employee {
    private int id;
    private String name;
    private boolean permanent;
    private Address address;
    private List<Integer> phoneNumbers;
    private String rol;
    private List<String> cities;
    private Properties properties;

    public Employee() {
        this.phoneNumbers = new ArrayList<>();
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setPhoneNumbers(List<Integer> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    public String info() {
        String info = this.name;
        for (int phoneNumber : phoneNumbers) {
            info += phoneNumber + "-"    ;
        }
        return info;
    }

    public void addPhoneNumber(int phoneNumber) {
        this.phoneNumbers.add(phoneNumber);
    }
}
