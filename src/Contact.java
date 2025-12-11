public class Contact {
    private String name;
    private String phone;
    private String email;
    private String address;

    public Contact(String name, String phone, String email, String address) {
        setName(name);
        setPhone(phone);
        setEmail(email);
        setAddress(address);
    }

    // VALIDATION
    private boolean isValidPhone(String phone) {
        return phone.matches("\\d+");
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }

    // GETTERS / SETTERS
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (!isValidPhone(phone))
            throw new IllegalArgumentException("Phone must contain only digits");
        this.phone = phone;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (!isValidEmail(email))
            throw new IllegalArgumentException("Invalid email format");
        this.email = email;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        this.address = (address == null ? "" : address);
    }

    @Override
    public String toString() {
        return "Name: " + name +
               "\nPhone: " + phone +
               "\nEmail: " + email +
               "\nAddress: " + address + "\n";
    }
}
