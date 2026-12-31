public class Parcel {
    private Sender sender;
    private Recipient recipient;
    private String contents;
    private String packaging;
    private double weight;
    private double length;
    private double width;
    private double height;
    private String status;
    private Staff staff;
    private String trackingNumber;

    public Parcel(){
    }

    public Parcel(Sender sender, Recipient recipient, String contents, String packaging, double weight, double length, double width, double height, String status, Staff staff, String trackingNumber){
        this.sender=sender;
        this.recipient=recipient;
        this.contents=contents;
        this.packaging=packaging;
        this.weight=weight;
        this.length=length;
        this.width=width;
        this.height=height;
        this.status=status;
        this.staff=staff;
        this.trackingNumber=trackingNumber;
    }

    public void setSender(Sender sender) {
        this.sender = sender;
    }
    public void setRecipient(Recipient recipient) {
        this.recipient = recipient;
    }
    public void setContents(String contents) {
        this.contents = contents;
    }
    public void setPackaging(String packaging) {
        this.packaging = packaging;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public void setLength(double length) {
        this.length = length;
    }
    public void setWidth(double width) {
        this.width = width;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setStaff(Staff staff) {
        this.staff = staff;
    }
    public void setTrackingNumber(String trackingNumber){
        this.trackingNumber=trackingNumber;
    }


    public Sender getSender() {
        return sender;
    }
    public Recipient getRecipient() {
        return recipient;
    }
    public String getContents() {
        return contents;
    }
    public String getPackaging() {
        return packaging;
    }
    public double getWeight() {
        return weight;
    }
    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }
    public String getStatus() {
        return status;
    }
    public Staff getStaff() {
        return staff;
    }
    public String getTrackingNumber(){
        return trackingNumber;
    }
}