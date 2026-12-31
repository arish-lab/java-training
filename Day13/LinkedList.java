class Node{
    int data;
    Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }  
}
class List{
    Node head;
    void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;

    }
    void Search(int data){
        Node temp = head;
        int position = 1;
        while(temp != null){
            temp = temp.next;
            if(temp.data == data){
                System.out.println("position Found " +position);
                return ;
            }
            temp = temp.next;
            position++;

        }
        System.out.println("Position not found");
    }
    void Delete(int data){
        if(head == null){
            return;
        }
        if(head.data == data){
            head = head.next;
            return;
        }
        Node temp = head;
        while(temp.next != null && temp.next.data !=data){
            temp = temp.next;

        }
        if(temp.next != null){
            temp.next = temp.next.next;
        }
        Display();
    }
    void Display(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+ " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
}

public class LinkedList{
    public static void main(String[] args) {
        List list = new List();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        list.Display();
        list.Search(20);
        list.Delete(30);
    }

}