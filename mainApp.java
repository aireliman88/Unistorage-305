import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class mainApp {
    private static class CancelToMenuException extends RuntimeException {
    }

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
            System.out.println("========================");
            System.out.println("1. Log In (Staff)");
            System.out.println("2. Parcel Tracking");
            System.out.println("3. Parcel Delivery");
            System.out.println("4. Exit System");

            while (true) {
                choice = readInt("Choose an Option (1-4): ");
                if (choice >= 1 && choice <= 4) {
                    break;
                }
                System.out.println("Invalid option. Please choose 1-4.");
            }

            switch (choice) {
                case 1:
                    System.out.print("\n Enter Username : ");
                    String username = input.nextLine().trim();
                    System.out.print(" Enter Password : ");
                    String password = input.nextLine().trim();

                    boolean found = false;
                    for (String[] s : staffList) {
                        if (username.equalsIgnoreCase(s[0].trim()) && password.equals(s[1].trim())) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("\nLogin Successful! Welcome " + username);
                        int staffChoice = 0;
                        while (staffChoice != 2) {
                            System.out.println("\n1. Update Customer Parcel");
                            System.out.println("2. Log Out");
                            while (true) {
                                staffChoice = readInt("Choose: ");
                                if (staffChoice == 1 || staffChoice == 2) {
                                    break;
                                }
                                System.out.println("Invalid option. Please choose 1 or 2.");
                            }

                            switch (staffChoice) {
                                case 1: {
                                    Parcel p = null;
                                    while (p == null) {
                                        System.out.print("Tracking Number (or 0 to go back): ");
                                        String trackNo = input.nextLine().trim();
                                        if (trackNo.equals("0")) {
                                            break;
                                        }
                                        if (trackNo.isEmpty()) {
                                            System.out.println("Tracking number cannot be empty. Please try again.");
                                            continue;
                                        }
                                        p = findParcel(trackNo);
                                        if (p == null) {
                                            System.out.println("Parcel not found. Please try again.");
                                        }
                                    }
                                    if (p == null) {
                                        break;
                                    }

                                    System.out.println("\nCurrent Status: " + p.getStatus());
                                    System.out.println("1. In Transit");
                                    System.out.println("2. Out for Delivery");
                                    System.out.println("3. Delivered");
                                    System.out.println("4. Go Back");

                                    int s;
                                    while (true) {
                                        s = readInt("Choose: ");
                                        if (s >= 1 && s <= 4) {
                                            break;
                                        }
                                        System.out.println("Invalid option. Please choose 1-4.");
                                    }

                                    if (s == 1) {
                                        p.setStatus("In Transit");
                                    } else if (s == 2) {
                                        p.setStatus("Out for Delivery");
                                    } else if (s == 3) {
                                        p.setStatus("Delivered");
                                    } else if (s == 4) {
                                        System.out.println("Update cancelled.");
                                        break;
                                    }

                                    p.setStaff(new Staff(username, 0, "", username, ""));
                                    saveParcels();
                                    System.out.println("Status updated: " + p.getStatus());
                                    break;
                                }
                                case 2:
                                    System.out.println("Logged out.");
                                    break;
                            }
                        }
                    } else {
                        System.out.println("\nWrong username or password.");
                    }
                    break;

                case 2: {
                    while (true) {
                        System.out.print("Tracking Number (or 0 to go back): ");
                        String trackInput = input.nextLine().trim();

                        if (trackInput.equals("0")) {
                            break;
                        }
                        if (trackInput.isEmpty()) {
                            System.out.println("Tracking number cannot be empty. Please try again.\n");
                            continue;
                        }

                        Parcel p = findParcel(trackInput);
                        if (p == null) {
                            System.out.println("Parcel not found. Please try again.\n");
                        } else {
                            System.out.println("\nStatus: " + p.getStatus() + "\n");
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.println("\n--- Register New Parcel (type 0 anytime to return to menu) ---");
                    try {
                        String senderName = readNonEmptyLineCancelable("Sender Name: ");
                        int senderPhone = readPositiveIntCancelable("Sender Phone: ");
                        String senderAddress = readNonEmptyLineCancelable("Sender Address: ");

                        String receiverName = readNonEmptyLineCancelable("Receiver Name: ");
                        int receiverPhone = readPositiveIntCancelable("Receiver Phone: ");
                        String receiverAddress = readNonEmptyLineCancelable("Receiver Address: ");

                        String contents = readNonEmptyLineCancelable("Contents: ");
                        String packaging = readNonEmptyLineCancelable("Packaging: ");

                        double weight = readPositiveDoubleCancelable("Weight (kg): ");
                        double length = readPositiveDoubleCancelable("Length (cm): ");
                        double width = readPositiveDoubleCancelable("Width (cm): ");
                        double height = readPositiveDoubleCancelable("Height (cm): ");

                        String trackingNumber;
                        while (true) {
                            trackingNumber = readNonEmptyLineCancelable("Enter Tracking Number : ");
                            if (findParcel(trackingNumber) != null) {
                                System.out.println("Tracking number already exists. Try another.");
                            } else {
                                break;
                            }
                        }

                        Sender sender = new Sender(sanitizeCsv(senderName), senderPhone, sanitizeCsv(senderAddress));
                        Recipient recipient = new Recipient(sanitizeCsv(receiverName), receiverPhone, sanitizeCsv(receiverAddress));

                        parcels.add(new Parcel(
                            sender,
                            recipient,
                            sanitizeCsv(contents),
                            sanitizeCsv(packaging),
                            weight,
                            length,
                            width,
                            height,
                            "Pending",
                            null,
                            sanitizeCsv(trackingNumber)
                        ));
                        saveParcels();

                        System.out.println("\nParcel registered!");
                        System.out.println("Tracking Number : " + trackingNumber);
                    } catch (CancelToMenuException e) {
                        System.out.println("\nCancelled. Returning to main menu.");
                    }
                    break;
                }

                case 4:
                    System.out.println("Exiting system...");
                    break;
            }
        }
    }

    private static String readNonEmptyLineCancelable(String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = input.nextLine().trim();
            if (val.equals("0")) {
                throw new CancelToMenuException();
            }
            if (!val.isEmpty()) {
                return val;
            }
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
                continue;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static int readPositiveIntCancelable(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
                continue;
            }
            if (line.equals("0")) {
                throw new CancelToMenuException();
            }
            try {
                int val = Integer.parseInt(line);
                if (val > 0) {
                    return val;
                }
                System.out.println("Please enter a number greater than 0 (or 0 to cancel).");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static double readPositiveDoubleCancelable(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
                continue;
            }
            if (line.equals("0")) {
                throw new CancelToMenuException();
            }
            try {
                double val = Double.parseDouble(line);
                if (val > 0) {
                    return val;
                }
                System.out.println("Please enter a value greater than 0 (or 0 to cancel).");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    private static String sanitizeCsv(String text) {
        return text == null ? "" : text.replace(",", " ").trim();
    }

    private static void loadStaff() {
        staffList.clear();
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
        String target = tracking.trim();
        for (Parcel p : parcels) {
            if (p.getTrackingNumber() != null && p.getTrackingNumber().trim().equalsIgnoreCase(target)) {
                return p;
            }
        }
        return null;
    }

    private static void loadParcels() {
        parcels.clear();
        try (Scanner file = new Scanner(new File("parcelList.txt"))) {
            while (file.hasNextLine()) {
                String line = file.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length == 11) {
                    Sender sender = new Sender(data[0].trim(), 0, "");
                    Recipient recipient = new Recipient(data[1].trim(), 0, "");
                    Staff staff = new Staff(data[9].trim(), 0, "", data[9].trim(), "");

                    Parcel p = new Parcel(
                        sender,
                        recipient,
                        data[2].trim(),
                        data[3].trim(),
                        Double.parseDouble(data[4].trim()),
                        Double.parseDouble(data[5].trim()),
                        Double.parseDouble(data[6].trim()),
                        Double.parseDouble(data[7].trim()),
                        data[8].trim(),
                        staff,
                        data[10].trim()
                    );
                    parcels.add(p);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("parcelList.txt not found");
        }
    }

    private static void saveParcels() {
        try (FileWriter writer = new FileWriter("parcelList.txt")) {
            for (Parcel p : parcels) {
                String staffName = (p.getStaff() != null && p.getStaff().getName() != null)
                    ? p.getStaff().getName()
                    : "";
                writer.write(
                    p.getSender().getName() + "," +
                    p.getRecipient().getName() + "," +
                    p.getContents() + "," +
                    p.getPackaging() + "," +
                    p.getWeight() + "," +
                    p.getLength() + "," +
                    p.getWidth() + "," +
                    p.getHeight() + "," +
                    p.getStatus() + "," +
                    staffName + "," +
                    p.getTrackingNumber() + "\n"
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving parcelList.txt");
        }
    }
}