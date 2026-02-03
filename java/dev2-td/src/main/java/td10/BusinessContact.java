package td10;

public class BusinessContact extends Contact{
    String companyName;
    String companyAddress;
    int companyPhone;

    public BusinessContact(String name, String firstName, String address, int phone, String companyName, String companyAddress, int companyPhone) {
        super(name, firstName, address, phone);
        this.companyName = companyName;
        this.companyAddress = companyAddress;
        this.companyPhone = companyPhone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public int getCompanyPhone() {
        return companyPhone;
    }

}
