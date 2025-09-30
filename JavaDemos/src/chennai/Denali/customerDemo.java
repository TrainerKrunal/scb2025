package chennai.Denali;

public class customerDemo {

    private  String name;



    private String email;
    private String accountType;
    private int contact;

    public customerDemo() {
    }

    public customerDemo(String name, String email, String accountType, int contact) {
        this.name = name;
        this.email = email;
        this.accountType = accountType;
        this.contact = contact;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getContact() {
        return contact;
    }

    public void setContact(int contact) {
        this.contact = contact;
    }
}
