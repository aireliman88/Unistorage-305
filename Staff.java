public class Staff extends Person {
    private String staffId;
    private String password;

    public Staff() {
        super();
    }

    public Staff(String name, String phoneNumber, String address, String staffId, String password) {
        super(name, phoneNumber, address);
        this.staffId = staffId;
        this.password = password;
    }

    public void setStaffId(String staffId) {
         this.staffId = staffId; }
    public void setPassword(String password) {
         this.password = password; }

    public String getStaffId() {
         return staffId; }
    public String getPassword() {
         return password; }
}
