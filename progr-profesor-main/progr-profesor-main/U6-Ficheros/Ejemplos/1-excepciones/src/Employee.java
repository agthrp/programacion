import java.util.List;

public class Employee {
    private int id;
    private String name;
    private boolean permanent;
    private Address address;
    private List<String> phoneNumbers;
    private String rol;
    private List<String> cities;
    private Properties properties;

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

    public void setPhoneNumbers(List<String> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    
}
