public class BranchOffice {
    private String name;
    private String address;

    public BranchOffice(String name, String address) {
        this.name = name;
        this.address = address;
    }
    
    // Getter and Setter Methods
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
