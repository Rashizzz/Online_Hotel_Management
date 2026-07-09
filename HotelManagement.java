import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    double pricePerDay;
    String bookingStatus;

    Room(int roomNumber, String roomType, double pricePerDay, String bookingStatus) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.bookingStatus = bookingStatus;
    }

    void displayRoom() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Status: " + bookingStatus);
        System.out.println();
    }
}

class Hotel {

    Scanner sc = new Scanner(System.in);
    Room[] rooms = new Room[100];
    int totalRooms = 50;


    Hotel() {

    for (int i = 0; i < 50; i++) {

        if (i < 15)
            rooms[i] = new Room(i + 1, "Single", 1000, "Vacant");

        else if (i < 35)
            rooms[i] = new Room(i + 1, "Double", 2000, "Vacant");

        else
            rooms[i] = new Room(i + 1, "Deluxe", 3000, "Vacant");

    }
}

void addRoom() {

    System.out.print("Enter Room Number : ");
    int roomNo = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Room Type : ");
    String roomType = sc.nextLine();

    System.out.print("Enter Price Per Day : ");
    double price = sc.nextDouble();
    sc.nextLine();

    System.out.print("Enter Status (Vacant/Occupied) : ");
    String status = sc.nextLine();

    rooms[roomNo - 1] = new Room(roomNo, roomType, price, status);

if (roomNo > totalRooms) {
    totalRooms = roomNo;
}

    System.out.println("Room Added Successfully.");

}

void viewAvailableRooms() {

    for (int i = 0; i < totalRooms; i++) {

        if (rooms[i].bookingStatus.equalsIgnoreCase("Vacant")) {

            rooms[i].displayRoom();

        }
        
    }

}

void bookRoom() {

    System.out.print("Enter Room Number : ");

    if (!sc.hasNextInt()) {
        System.out.println("Enter Valid Room Number");
        sc.next();
        return;
    }

    int roomNo = sc.nextInt();
    sc.nextLine();

    if (roomNo < 1 || roomNo > 100) {
        System.out.println("Invalid Room Number");
        return;
    }

    if (rooms[roomNo - 1] == null) {
        System.out.println("Room Not Found");
        return;
    }

    if (rooms[roomNo - 1].bookingStatus.equalsIgnoreCase("Occupied")) {

        System.out.println("Room Not Available");
        return;

    }

    rooms[roomNo - 1].displayRoom();

    System.out.print("Confirm Booking (yes/no) : ");
    String choice = sc.nextLine();

    if (choice.equalsIgnoreCase("yes")) {

        rooms[roomNo - 1].bookingStatus = "Occupied";
        System.out.println("Room Booked Successfully");

    } else {

        System.out.println("Booking Cancelled");

    }

}

void searchRoom() {

    System.out.print("Enter Room Number : ");

    if (!sc.hasNextInt()) {
        System.out.println("Enter Valid Room Number");
        sc.next();
        return;
    }

    int roomNo = sc.nextInt();

    if (roomNo < 1 || roomNo > 100) {
        System.out.println("Invalid Room Number");
        return;
    }

    if (rooms[roomNo - 1] == null) {
        System.out.println("Room Not Found");
        return;
    }

    rooms[roomNo - 1].displayRoom();

}

void checkOut() {

    System.out.print("Enter Room Number : ");
    int roomNo = sc.nextInt();

    if (rooms[roomNo - 1].bookingStatus.equalsIgnoreCase("Vacant")) {

        System.out.println("Room Already Vacant");
        return;

    }

    System.out.print("Enter Number of Days Stayed : ");
    int days = sc.nextInt();

    double amount = days * rooms[roomNo - 1].pricePerDay;

    Payment pay = new Payment(
            rooms[roomNo - 1].roomNumber,
            rooms[roomNo - 1].roomType,
            rooms[roomNo - 1].pricePerDay,
            rooms[roomNo - 1].bookingStatus);

    if (pay.payment(amount)) {

    rooms[roomNo - 1].bookingStatus = "Vacant";
    System.out.println("Check Out Successful");

}
else {

    System.out.println("Check Out Cancelled");
    System.out.println("Please Complete the Payment.");

}

}

void totalAvailableRooms() {

    int count = 0;

    for (int i = 0; i < totalRooms; i++) {

        if (rooms[i].bookingStatus.equalsIgnoreCase("Vacant")) {

            count++;

        }

    }

    System.out.println("Total Available Rooms : " + count);

}

void exit() {

    System.out.println("Thank You For Visiting HOTEL NIHADHI");

}



}

class Payment {

    int roomNumber;
    String roomType;
    double pricePerDay;
    String bookingStatus;

    Payment(int roomNumber, String roomType, double pricePerDay, String bookingStatus) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.bookingStatus = bookingStatus;

    }

    boolean payment(double amount) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Total Bill : " + amount);
        System.out.print("Enter Payment Amount : ");
        double payAmount = sc.nextDouble();

        if (payAmount == amount) {

            System.out.println("Payment Successful");
            return true;

        } else {

            System.out.println("Payment Failed");
            System.out.println("Please Pay the Correct Amount");
            return false;

        }

    }
}

public class HotelManagement {

    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    Hotel hotel = new Hotel();

    while (true) {

        System.out.println("\n===== WELCOME TO HOTEL NIHADHI =====");

        System.out.println("Enter Role");
        System.out.println("Admin");
        System.out.println("Customer");
        System.out.println("Exit");
        System.out.print("Role : ");

        String role = sc.next();

        if (role.equalsIgnoreCase("Admin")) {

            while (true) {

                System.out.println("\n----- ADMIN MENU -----");
                System.out.println("1. Add Room");
                System.out.println("2. Search Room");
                System.out.println("3. Total Available Rooms");
                System.out.println("4. Back");

                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();

                if (choice == 1)
                    hotel.addRoom();

                else if (choice == 2)
                    hotel.searchRoom();

                else if (choice == 3)
                    hotel.totalAvailableRooms();

                else if (choice == 4)
                    break;

                else
                    System.out.println("Invalid Choice");
            }

        }

        else if (role.equalsIgnoreCase("Customer")) {

            while (true) {

                System.out.println("\n----- CUSTOMER MENU -----");
                System.out.println("1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Check Out");
                System.out.println("4. Search Room");
                System.out.println("5. Total Available Rooms");
                System.out.println("6. Back");

                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();

                if (choice == 1)
                    hotel.viewAvailableRooms();

                else if (choice == 2)
                    hotel.bookRoom();

                else if (choice == 3)
                    hotel.checkOut();

                else if (choice == 4)
                    hotel.searchRoom();

                else if (choice == 5)
                    hotel.totalAvailableRooms();

                else if (choice == 6)
                    break;

                else
                    System.out.println("Invalid Choice");
            }

        }

        else if (role.equalsIgnoreCase("Exit")) {

            hotel.exit();
            break;

        }

        else {

            System.out.println("Invalid Role");

        }
    }
sc.close();
    }
}