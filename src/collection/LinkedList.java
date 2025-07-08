package collection;
//memory efficiency
public class LinkedList {
    Node head;
    private int size;
    LinkedList(){
        this.size=0;
    }
    class Node{
        String data;
        Node next;
        Node(String data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    //add first,last;
    public void addFirst(String data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
        System.out.println("done");
    }
    //add last
    public void addLast(String data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node currNode=head;
        while(currNode.next!=null){
            currNode=currNode.next;
        }
        currNode.next=newNode;
        System.out.println("done");
    }
    //Print
    public void PrintList(){
        if(head==null){
            System.out.println("the list is empty");
            return;
        }
        Node currNode=head;
        while(currNode!=null){
            System.out.print(currNode.data+"->");
            currNode=currNode.next;
        }
        System.out.println("NULL");
    }
    //Delete Fisrt,last
    public void DelFirst(){
        if(head==null){
            System.out.println("The list is empty");
            return;
        }
        size--;
        head=head.next;
    }
    public void DelLast(){
        if(head==null){
            System.out.println("this is empty list");
            return;
        }
        size--;

        if(head.next==null){
            head=null;
            return;
        }
        Node SecondNode=head;
        Node LastNode=head.next;
        while(LastNode.next!=null){
            LastNode=LastNode.next;
            SecondNode=SecondNode.next;
        }
        SecondNode.next=null;
    }
    public int getSize(){
        return size;
    }
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.addFirst("a");
        list.addFirst("is");
        list.PrintList();
        list.addLast("list");
        list.PrintList();
        list.addFirst("This");
        list.PrintList();
        list.DelFirst();
        list.PrintList();
        list.DelLast();
        list.PrintList();
        System.out.println(list.getSize());
        list.addFirst("this");
        System.out.println(list.getSize());
    }
}
