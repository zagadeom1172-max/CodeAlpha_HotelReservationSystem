package hotel;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Room {

    int roomNumber;
    boolean booked;
    String roomType;
    double price;

    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
    }
}

class Booking {

    String customerName;
    String mobileNumber;
    int roomNumber;
    String roomType;
    int days;
    double roomCharge;
    double gst;
    double totalBill;

    String checkInTime;
    String checkOutTime;

    Booking(String customerName,
            String mobileNumber,
            int roomNumber,
            String roomType,
            int days,
            double roomCharge,
            double gst,
            double totalBill,
            String checkInTime) {

        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.days = days;
        this.roomCharge = roomCharge;
        this.gst = gst;
        this.totalBill = totalBill;
        this.checkInTime = checkInTime;
        this.checkOutTime = "Not Checked Out";
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        // Standard Rooms
        for (int i = 101; i <= 105; i++) {
            rooms.add(new Room(i, "Standard", 1000));
        }

        // Deluxe Rooms
        for (int i = 106; i <= 110; i++) {
            rooms.add(new Room(i, "Deluxe", 2000));
        }

        // Super Deluxe Rooms
        for (int i = 111; i <= 115; i++) {
            rooms.add(new Room(i, "Super Deluxe", 3000));
        }

        // Luxury Suite Rooms
        for (int i = 116; i <= 120; i++) {
            rooms.add(new Room(i, "Luxury Suite", 5000));
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      HOTEL RESERVATION");
            System.out.println("=================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Check-Out / Cancel Booking");
            System.out.println("5. Total Bookings");
            System.out.println("6. Search Booking");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nAVAILABLE ROOMS");

                    for (Room room : rooms) {

                        if (!room.booked) {

                            System.out.println(
                                    "Room No: " + room.roomNumber
                                            + " | Type: "
                                            + room.roomType
                                            + " | Price: ₹"
                                            + room.price + "/day");
                        }
                    }
                    break;

                case 2:

                    System.out.println("\nAVAILABLE ROOMS");

                    boolean available = false;

                    for (Room room : rooms) {

                        if (!room.booked) {

                            System.out.println(
                                    "Room No: " + room.roomNumber
                                            + " | Type: "
                                            + room.roomType
                                            + " | Price: ₹"
                                            + room.price + "/day");

                            available = true;
                        }
                    }

                    if (!available) {

                        System.out.println(
                                "No Rooms Available!");
                        break;
                    }

                    System.out.print(
                            "\nSelect Room Number: ");

                    int roomNo = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == roomNo
                                && !room.booked) {

                            found = true;

                            System.out.print(
                                    "Customer Name: ");
                            String name = sc.nextLine();

                            System.out.print(
                                    "Mobile Number: ");
                            String mobile = sc.nextLine();

                            System.out.print(
                                    "Number of Days: ");
                            int days = sc.nextInt();
                            sc.nextLine();

                            double roomCharge =
                                    room.price * days;

                            double gst =
                                    roomCharge * 0.18;

                            double totalBill =
                                    roomCharge + gst;

                            String checkIn =
                                    LocalDateTime.now()
                                            .format(formatter);

                            room.booked = true;

                            bookings.add(
                                    new Booking(
                                            name,
                                            mobile,
                                            roomNo,
                                            room.roomType,
                                            days,
                                            roomCharge,
                                            gst,
                                            totalBill,
                                            checkIn));

                            System.out.println(
                                    "\nROOM BOOKED SUCCESSFULLY");

                            System.out.println(
                                    "\n===== BILL =====");

                            System.out.println(
                                    "Customer : "
                                            + name);

                            System.out.println(
                                    "Room No  : "
                                            + roomNo);

                            System.out.println(
                                    "Room Type: "
                                            + room.roomType);

                            System.out.println(
                                    "Days     : "
                                            + days);

                            System.out.println(
                                    "Room Charge : ₹"
                                            + roomCharge);

                            System.out.println(
                                    "GST (18%)   : ₹"
                                            + gst);

                            System.out.println(
                                    "Total Bill  : ₹"
                                            + totalBill);

                            System.out.println(
                                    "Check-In    : "
                                            + checkIn);

                            break;
                        }
                    }

                    if (!found) {

                        System.out.println(
                                "Invalid Room Number!");
                    }

                    break;
                case 3:

                    if (bookings.isEmpty()) {

                        System.out.println(
                                "\nNo Bookings Found!");
                    }
                    else {

                        System.out.println(
                                "\n========== ALL BOOKINGS ==========");

                        for (Booking b : bookings) {

                            System.out.println(
                                    "\n--------------------------------");

                            System.out.println(
                                    "Customer Name : "
                                            + b.customerName);

                            System.out.println(
                                    "Mobile Number : "
                                            + b.mobileNumber);

                            System.out.println(
                                    "Room Number   : "
                                            + b.roomNumber);

                            System.out.println(
                                    "Room Type     : "
                                            + b.roomType);

                            System.out.println(
                                    "Days Stay     : "
                                            + b.days);

                            System.out.println(
                                    "Room Charge   : ₹"
                                            + b.roomCharge);

                            System.out.println(
                                    "GST           : ₹"
                                            + b.gst);

                            System.out.println(
                                    "Total Bill    : ₹"
                                            + b.totalBill);

                            System.out.println(
                                    "Check-In      : "
                                            + b.checkInTime);

                            System.out.println(
                                    "Check-Out     : "
                                            + b.checkOutTime);
                        }
                    }
                    break;

                case 4:

                    System.out.print(
                            "\nEnter Room Number: ");

                    int cancelRoom =
                            sc.nextInt();

                    boolean cancelled =
                            false;

                    for (Room room : rooms) {

                        if (room.roomNumber
                                == cancelRoom
                                && room.booked) {

                            room.booked = false;

                            for (Booking b : bookings) {

                                if (b.roomNumber
                                        == cancelRoom) {

                                    String checkOut =
                                            LocalDateTime
                                                    .now()
                                                    .format(
                                                            formatter);

                                    b.checkOutTime =
                                            checkOut;

                                    System.out.println(
                                            "\n===== CHECK OUT DETAILS =====");

                                    System.out.println(
                                            "Customer : "
                                                    + b.customerName);

                                    System.out.println(
                                            "Room No  : "
                                                    + b.roomNumber);

                                    System.out.println(
                                            "Check-In : "
                                                    + b.checkInTime);

                                    System.out.println(
                                            "Check-Out: "
                                                    + b.checkOutTime);

                                    break;
                                }
                            }

                            cancelled = true;

                            System.out.println(
                                    "\nRoom Released Successfully!");

                            break;
                        }
                    }

                    if (!cancelled) {

                        System.out.println(
                                "Booking Not Found!");
                    }

                    break;

                case 5:

                    System.out.println(
                            "\nTotal Bookings = "
                                    + bookings.size());

                    break;

                case 6:

                    System.out.print(
                            "\nEnter Room Number: ");

                    int searchRoom =
                            sc.nextInt();

                    boolean searchFound =
                            false;

                    for (Booking b : bookings) {

                        if (b.roomNumber
                                == searchRoom) {

                            System.out.println(
                                    "\n===== BOOKING DETAILS =====");

                            System.out.println(
                                    "Customer Name : "
                                            + b.customerName);

                            System.out.println(
                                    "Mobile Number : "
                                            + b.mobileNumber);

                            System.out.println(
                                    "Room Number   : "
                                            + b.roomNumber);

                            System.out.println(
                                    "Room Type     : "
                                            + b.roomType);

                            System.out.println(
                                    "Days Stay     : "
                                            + b.days);

                            System.out.println(
                                    "Total Bill    : ₹"
                                            + b.totalBill);

                            System.out.println(
                                    "Check-In      : "
                                            + b.checkInTime);

                            System.out.println(
                                    "Check-Out     : "
                                            + b.checkOutTime);

                            searchFound = true;

                            break;
                        }
                    }

                    if (!searchFound) {

                        System.out.println(
                                "Booking Not Found!");
                    }

                    break;

                case 7:

                    System.out.println(
                            "\nThank You For Using Hotel Reservation System!");

                    break;

                default:

                    System.out.println(
                            "\nInvalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}