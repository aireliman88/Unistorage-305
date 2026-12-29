public class Staff extends Person{
    private String staffId;
    private String password;

    public staff(){
        suoer();
    }

    public Staff(String name, int phoneNumber, Staff address, String staffId, String password){
        super(name, phoneNumber, address);
        this.staffId=staffId;
        this.password=password;
    }

    public void setStaffId(){
        this.staffId=staffId;
    }
    public void setPassword(){
        this.password=password;
    }

    public String getStaffId(){
        return staffId;
    }
    public String getPassword(){
        return password;
    }

    
}