public class DoublyLL 
{
    static class Node
    {
        int data;
        Node prev;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    private Node head;
    private Node tail;
    private int size;
    DoublyLL()
    {
        this.head=null;
        this.tail=null;
        int size=0;
    }
    public void insertAtHead(int data)
    {
        Node newNode=new Node(data);
        if(head==null && tail==null)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
        size++;
    }
    public void insertAtTail(int data)
    {
        Node newNode=new Node(data);
        if(head==null && tail==null)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            newNode.prev=tail;
            tail.next=newNode;
            tail=newNode;
        }
        size++;
    }
    public void insertAtPos(int data)
    {
        
    }

    public static void main(String[] args)
    {

    }
}
