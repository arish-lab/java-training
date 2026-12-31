
class Node{
    int data;
    Node next;
    Node prev;

    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
class DoubleList{
    Node  head;
    Node tail;
void  insertAtBegin(int data){
    Node newNode = new Node(data);
    if(head == null){
        head = tail = newNode;
        return;

    }
   
    head.prev = newNode;
     newNode.next = head;
    head = newNode;
}
void insertAtEnd(int data){
    Node newNode = new Node(data);
    if(head == null){
        head = tail = newNode;
        return;
    }
    head.next = newNode;
    newNode.prev = tail;
    tail = newNode;

}

void DisplayFor(){
    Node temp = head;
    while( temp != null){
        System.out.print(temp.data + " <-> ");
        temp = temp.next;
    }
    System.out.println("Null");
    
}
void DisplayBack(){
    Node temp = tail;
    while(temp != null){
        System.out.print(temp.data + " <-> ");
        temp = temp.prev;
    }
    System.out.println("Null");
}

}



public class DoubleLinkedList {
    public static void main(String[] args) {
       DoubleList List = new DoubleList();
       List.insertAtEnd(10); 
       List.insertAtEnd(20); 
       List.insertAtEnd(30); 
       List.insertAtEnd(40); 
       List.insertAtBegin(50); 
       List.DisplayFor();
       List.DisplayBack();
    }
    
}
