public class CircluarSinglyLL
{
    static class Node
    {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;
    private int size;

    public CircluarSinglyLL()
    {
        head = null;
        tail = null;
        size = 0;
    }

    public void insertAtHead(int data)
    {
        Node newNode= new Node(data);
        if(head==null)
        {
            head=newNode;
            tail=newNode;
            tail.next=head;
        }
        newNode.next=head;
        head=newNode;
        tail.next=head;

        size++;
    }
    public void insertAtTail(int data)
    {
        Node newNode=new Node(data);
        if(tail==null)
        {
            head=newNode;
            tail=newNode;
            tail.next=newNode;
        }
        tail.next=newNode;
        tail=newNode;
        tail.next=head;

        size++;
    }
    public void insertAtPos(int position,int data)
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
        if(position==size+1)
        {
            insertAtTail(data);
            return;
        }
        Node newNode=new Node(data);
        Node prevNode=head;

        for(int i=1;i<position-2;i++)
        {
            prevNode=prevNode.next;
        }

        Node currNode=newNode;
        Node nextNode=prevNode.next;

        prevNode.next=currNode;
        currNode.next=nextNode;

        size++;
    }
    public void printList()
    {
        if(head==null)
        {
            System.out.println("Cannot print bec empty.");
        }
        Node curr=head;
        do
        {
            System.out.println(curr.data+" ");
            curr=curr.next;
        }
        while(curr!=head);
    }
    public boolean search(int target)
    {
        if(head==null)
        {
            return false;
        }
        Node curr=head;
        do
        {
            if(curr.data==target)
            {
                return true;
            }
            curr=curr.next;
        }
        while(curr!=head);
        return false;
    }
    public void deleteHead()
    {
        if(head==null)
        {
            System.out.println("Empty hae");
            return;
        }
        if(head==tail)
        {
            head=null;
            tail=null;
            size=0;
            return;
        }
        Node temp=head;

        head=head.next;
        temp.next=null;
        tail.next=head;

        size--;
    }
    public void deleteTail()
    {
        if(head==null)
        {
            System.out.println("Empty hae");
            return;
        }
        if(head==tail)
        {
            head=null;
            tail=null;
            size=0;
            return;
        }
        Node prevNode=head;
        for(int i=0;i<=size-2;i++)
        {
            prevNode = prevNode.next;
        }
        prevNode.next=head;
        tail.next=null;
        tail=prevNode;

        size--;
    }
    public void deleteAtPos(int position)
    {
        if (position==size)
        {
            deleteTail();
            return;
        }
        Node prevNode=head;

        for (int i=1;i<=position-2;i++)
        {
            prevNode=prevNode.next;
        }
        Node currNode=prevNode.next;
        Node nextNode=currNode.next;

        prevNode.next=nextNode;
        currNode.next=null;

        size--;
    }
}