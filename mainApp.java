import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class mainApp {
    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Parcel> parcels = new ArrayList<>();
    private static ArrayList<String[]> staffList = new ArrayList<>();

    public static void main(String[] args) {
        loadStaff();
        loadParcels();
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n========================");
            System.out.println("    Unistorage Parcel     ");
            System.out.println("\n========================");
            System.out.println("1. Log In (Staff)");
            System.out.println("2. Parcel Tracking");
            System.out.println("3. Parcel Delivery");
            System.out.println("4. Exit System");
            System.out.print("Choose an Option (1-4): ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("\n Enter Username : ");
                    String username = input.nextLine();
                    System.out.print("\n Enter Password : ");
                    String password = input.nextLine();

                    boolean found = false;
                    for (String[] s : staffList) {
                        if (username.equalsIgnoreCase(s[0]) && password.equals(s[1])) {
                            found = true;
                        }
                    }

                    if (found) {
                        System.out.println("\nLogin Successful! Welcome " + username);
                        int staffChoice = 0;
                        while (staffChoice != 2) {
                            System.out.println("\n1. Update Customer Parcel");
                            System.out.println("2. Log Out");
                            System.out.print("Choose: ");
                            staffChoice = input.nextInt();
                            input.nextLine();

                            switch (staffChoice) {
                                case 1: {
                                    System.out.print("Tracking Number: ");
                                    Parcel p = findParcel(input.nextLine());
                                    if (p == null) {
                                        System.out.println("Parcel not found.");
                                        break;
                                    }
                                    System.out.println("Current Status: " + p.getStatus());
                                    System.out.println("1. In Transit");
                                    System.out.println("2. Out for Delivery");
                                    System.out.println("3. Delivered");
                                    System.out.println("4. Go Back");
                                    System.out.print("Choose: ");
                                    int s = input.nextInt();
                                    input.nextLine();

                                    if (s == 1) {
                                        p.setStatus("In Transit");
                                    } else if (s == 2) {
                                        p.setStatus("Out for Delivery");
                                    } else if (s == 3) {
                                        p.setStatus("Delivered");
                                    } else if (s == 4) {
                                        break;
                                    } else {
                                        System.out.println("Invalid option.");
                                        break;
                                    }
                                    System.out.println("Status updated: " + p.getStatus());
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("\nWrong username or password.");
                    }
                    break;

                case 2: {
                    System.out.print("Tracking Number: ");
                    Parcel p = findParcel(input.nextLine());
                    if (p == null) {
                        System.out.println("Parcel not found.");
                    } else {
                        System.out.println("Status: " + p.getStatus());
                    }
                    break;
                }

                case 3: {
                   System.out.print("Sender Name: ");
                   String senderName = input.nextLine();
                   System.out.print("Sender Phone: ");
                   int senderPhone = input.nextInt();
                   input.nextLine();
                   System.out.print("Sender Address: ");
                   String senderAddress = input.nextLine();
                   System.out.print("Receiver Name: ");
                   String receiverName = input.nextLine();
                   System.out.print("Receiver Phone: ");
                   int receiverPhone = input.nextInt();
                   input.nextLine();
                   System.out.print("Receiver Address: ");
                   String receiverAddress = input.nextLine();
                   System.out.print("Contents: ");
                   String contents = input.nextLine();
                   System.out.print("Packaging: ");
                   String packaging = input.nextLine();
                   System.out.print("Weight (kg): ");
                   double weight = input.nextDouble();
                   System.out.print("Length (cm): ");
                   double length = input.nextDouble();
                   System.out.print("Width (cm): ");
                   double width = input.nextDouble();
                   System.out.print("Height (cm): ");
                   double height = input.nextDouble();
                   input.nextLine();
                   String trackingNumber;

                   while(true) {
                    System.out.print("Enter Tracking Number : ");
                    trackingNumber = input.nextLine().trim();
                    if(trackingNumber.isEmpty()) {
                        System.out.println("Tracking number cannot be empty!");
                    }else if(findParcel(trackingNumber) != null) {
                        System.out.println("Tracking number already exists.");
                    } else {
                        break;
                    }
                }
                    
                   parcels.add(new Parcel(new Sender(senderName, senderPhone, senderAddress), new Recipient(receiverName, receiverPhone, receiverAddress), 
                   contents, packaging, weight, length, width, height, "Pending", null, trackingNumber));
                    
                   System.out.println("\nParcel registered!");
                   System.out.println("Tracking Number : "+ trackingNumber);
                   break;

                }
            }
        }
    }

    private static void loadStaff() {
        try (Scanner file = new Scanner(new File("staff.txt"))) {
            while (file.hasNextLine()) {
                String[] data = file.nextLine().split(",");
                if (data.length == 2) {
                    staffList.add(data);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("staff.txt not found");
        }
    }

    private static Parcel findParcel(String tracking) {
        for (Parcel p : parcels) {
            if (p.getTrackingNumber().equalsIgnoreCase(tracking)) {
                return p;
            }
        }
        return null;
    }

    private static void loadParcels() {
        try (Scanner file = new Scanner(new File("parcelList.txt"))) {
            while (file.hasNextLine()) {
                String[] data = file.nextLine().split(",");
            }
        } catch (FileNotFoundException e) {
            System.out.println("parcelList.txt not found");
        }
    }
}
