
import java.util.Scanner;

class Node {

    int id;
    Node next;

    Node(int id) {
        this.id = id;
        this.next = null;
    }
}

class LinkedList {

    Node head;

    void insertAtBeginning(int id) {
        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;
        System.out.println("Emergency Patient Registered Successfully");
    }

    void insertAtEnd(int id) {
        Node newNode = new Node(id);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Patient Registered Successfully");
    }

    void delete(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }
        if (head.id == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    void search(int id) {
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Patient Not Found");
    }

    void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }
        Node temp = head;
        System.out.println("Current Patient Queue:");
        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

public class HospitalQueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();
        while (true) {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    list.insertAtBeginning(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Enter Patient ID: ");
                    list.insertAtEnd(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter Patient ID: ");
                    list.delete(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter Patient ID: ");
                    list.search(sc.nextInt());
                    break;
                case 5:
                    list.display();
                    break;
                case 6:
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
