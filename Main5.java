import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean[] seats = new boolean[5];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat is already booked!");
        }

        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " reserved successfully!");
    }

    boolean areSeatsFull() {
        for (boolean booked : seats) {
            if (!booked) {
                return false;
            }
        }
        return true;
    }
}

public class Main5 {
    public static void main(String[] args) {
        System.out.println("Name: H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");
        
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            while (!r.areSeatsFull()) {
                System.out.print("Enter seat number (1-5), or 0 to exit: ");

                try {
                    int seatNo = sc.nextInt();

                    if (seatNo == 0) {
                        System.out.println("Exiting reservation.");
                        break;
                    }

                    r.reserveSeat(seatNo);
                } catch (SeatAlreadyBookedException e) {
                    System.out.println(e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Incorrect input! Enter a valid number.");
                    sc.nextLine();
                }
            }

            if (r.areSeatsFull()) {
                System.out.println("All seats are booked.");
            }
        } finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}