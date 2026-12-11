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

    public Employee () {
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

    public void setAdders(Address address) {
        this.address = address;
    }

    public void setPhoneNumbers(List<Integer> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setCities(List<String> cities) {
        this.cities = cities;
    }

    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    public void addTelephoneNumber(int telephoneNumber) {
        this.phoneNumbers.add(telephoneNumber);
    }

    public String info() {
        String valido = permanent ? "Yes" : "No";
        return String.format("Id: %s - Name: %s - Permanent: %s - Phone Number: %s",
                this.id, this.name, valido, this.phoneNumbers);
    }
}
