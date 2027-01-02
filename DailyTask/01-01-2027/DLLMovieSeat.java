
import java.util.Scanner;

class Node {
    int seat;
    Node prev;
    Node next;

    Node(int seat) {
        this.seat = seat;
        this.prev = null;
        this.next = null;
    }
}

class Booking {
    Node head = null;
    Node current = null;

    void addSeat(int seat) {
        Node temp = head;

        while (temp != null) {
            if (temp.seat == seat) {
                System.out.println("Seat already booked!");
                return;
            }
            temp = temp.next;
        }

        Node newNode = new Node(seat);

        if (head == null) {
            head = newNode;
            current = newNode;
        } else {
            temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }

        System.out.println("Seat " + seat + " booked successfully");
    }

    void nextSeat() {
        if (current == null) {
            System.out.println("No seats available");
        } else if (current.next == null) {
            System.out.println("No next seat");
        } else {
            current = current.next;
            System.out.println("Current seat: " + current.seat);
        }
    }

    void previousSeat() {
        if (current == null) {
            System.out.println("No seats available");
        } else if (current.prev == null) {
            System.out.println("No previous seat");
        } else {
            current = current.prev;
            System.out.println("Current seat: " + current.seat);
        }
    }

    void removeSeat(int seat) {
        Node temp = head;

        while (temp != null && temp.seat != seat) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Seat not found");
            return;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        if (current == temp) {
            if (temp.next != null) {
                current = temp.next;
            } else {
                current = temp.prev;
            }
        }

        System.out.println("Seat " + seat + " removed successfully");
    }

    void display() {
        Node temp = head;

        if (head == null) {
            System.out.println("No seats booked");
            return;
        }

        System.out.println("Booked seats:");

        while (temp != null) {
            System.out.print(temp.seat + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class DLLMovieSeat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Booking b = new Booking();

        while (true) {
            System.out.println("\n1. Book Seat");
            System.out.println("2. Next Seat");
            System.out.println("3. Previous Seat");
            System.out.println("4. Remove Seat");
            System.out.println("5. Display Seats");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter seat number: ");
                    b.addSeat(sc.nextInt());
                    break;

                case 2:
                    b.nextSeat();
                    break;

                case 3:
                    b.previousSeat();
                    break;

                case 4:
                    System.out.print("Enter seat number: ");
                    b.removeSeat(sc.nextInt());
                    break;

                case 5:
                    b.display();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
