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
    public void insertAtPos(int data, int position)
    {
        if(position<1 || position>size+1)
        {
            System.out.println("Invalid Position");
            return;
        }
        if(position==1)
        {
            insertAtHead(data);
            return;
        }
        if(position ==size+1)
        {
            insertAtTail(data);
            return;
        }
        Node temp=head;
        for(int i=0;i<position-2;i++)
        {
            temp=temp.next;
        }
        Node prevNode=temp;
        Node nextNode=prevNode.next;
        Node currNode=new Node(data);
        
        currNode.prev=prevNode;
        prevNode.next=currNode;
        currNode.next=nextNode;
        nextNode.prev=currNode;

        size++;

    }
    public void printList()
    {
        Node t=head;
        while(t!=null)
        {
            System.out.print(t.data);
            t=t.next;
        }
        System.out.println();
    }
    public boolean searchInLL(int tar)
    {
        if(head==null)
        {
            System.out.println("No LL Exists");
            return false;
        }
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==tar)
            {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public void update(int oldvalue,int newvalue)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==oldvalue)
            {
                temp.data=newvalue;
            }
            temp=temp.next;
        }
    }
    public void deletehead()
    {
        if(head==null)
        {
            System.out.println("No need to deltele ll is empty");
            return;
        }
        if(head==tail)
        {
            head=null;
            tail=null;
            size=0;
            return;
        }
        head=head.next;
        head.prev=null;

        size--;
    }
    public void deletetail()
    {
        if(head==null)
        {
            System.out.println("No need to deltele ll is empty");
            return;
        }
        if(head==tail)
        {
            head=null;
            tail=null;
            size=0;
            return;
        }
        Node currnode=tail;
        Node prevnode=tail.prev;

        prevnode.next=null;
        currnode.prev=null;
        tail=prevnode;

        size--;
    }
    public void deleteAtPos(int pos)
    {
        if(head==null)
        {
            System.out.println("NO need");
            return;
        }
        if(pos==1)
        {
            deletehead();
            return;
        }
        if(pos==size)
        {
            deletetail();
            return;
        }
        Node currnode=head;
        for(int i=0;i<pos-1;i++)
        {
            currnode=currnode.next;
        }
        Node prevNode=currnode.prev;
        Node nextNode=currnode.next;

        prevNode.next=nextNode;
        nextNode.prev=prevNode;

        currnode.next=null;
        currnode.prev=null;

        size--;
    }
    public static void main(String[] args)
    {

    }
}
