public class SinglyLL
{
    static class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    private Node head;
    private Node tail;
    private int size;
    public SinglyLL()
    {
        this.head=null;
        this.tail=null;
        this.size=0;
    }
    public void insertAtHead(int data)
    {
        Node newnode=new Node(data);
        if(head==null && tail==null)
        {
            head=newnode;
            tail=newnode;
        }
        else 
        {
            newnode.next=head;
            head=newnode;
        }
        size++;
    }
    public void insertAtTail(int data)
    {
        Node newnode=new Node(data);
        if(head==null && tail==null)
        {
            head=newnode;
            tail=newnode;
        }
        else
        {
            tail.next=newnode;
            tail=newnode;
        }
        size++;
    }
    public void insertAtPos(int pos,int data)
    {
        if(pos<1 || pos>size+1)
        {
            return;
        }
        else if(pos==1)
        {
            insertAtHead(data);
            return;
        }
        else if(pos==size+1)
        {
            insertAtTail(data);
            return;
        }
        else
        {
            Node prevNode=head;
            for(int i=1;i<=pos-2;i++)
            {
                prevNode=prevNode.next;
            }
            Node newNode=new Node(data);
            
            newNode.next=prevNode.next;
            prevNode.next=newNode;

            size++;
        }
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
    public boolean search(int target)
    {
        Node t=head;
        while(t!=null)
        {
            if(t.data==target)
            {
                return true;
            }
            else
            {
                t=t.next;
            }
        }
        return false;
    }
    public int findPos(int target)
    {
        Node t=head;
        int pos=1;
        while(t!=null)
        {
            if(t.data==target)
            {
                return pos;
            }
            else{
                t=t.next;
                pos++;
            }
        }
        return -1;
    }
    public void updatePos(int pos,int newData)
    {
        if(pos<1 || pos>size+1)
        {
            System.out.println("Invalid pos");
            return;
        }
        Node t=head;
        for(int i=1;i<=pos-1;i++)
        {
            t=t.next;
        }
        t.data=newData;
    }
    public boolean updateVal(int oldValue,int newValue)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==oldValue)
            {
                temp.data=newValue;
                return true; //First occurence
            }
            temp=temp.next;
        }
        return false;
    }
    public void deletehead()
    {
        if(head==null)
        {
            System.out.println("No head present");
            return;
        }
        head=head.next;
        size--;
        if(head==null)
        {
            tail=null;
        }
    }
    public void deletetail()
    {
        if(head==null)
        {
            System.out.println("LL is empty");
            return;
        }
        if(head==tail)
        {
            head=null;
            tail=null;
            size=0;
            return;
        }
        Node t=head;
        for(int i=1;i<=size-2;i++)
        {
            t=t.next;
        }
        t.next=null;
        tail=t;
        size--;
    }
    public void deletePos(int pos)
    {
        if(pos<1 || pos>size+1)
        {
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
        Node prv=head;
        for(int i=1;i<=pos-2;i++)
        {
            prv=prv.next;
        }
        Node cur=prv.next;
        Node frw=cur.next;

        prv.next=frw;
        cur.next=null;
        size--;
    }
    public boolean deleteValue(int target)
    {
        if(head==null)
        {
            return false;
        }
        if(head.data==target)
        {
            deletehead();
            return true;
        }
        Node prv=head;
        Node cur=head.next;

        while(cur!=null)
        {
            if(cur.data==target)
            {
                Node frw=cur.next;

                prv.next=frw;
                cur.next=null;
                if(tail==cur)
                {
                    tail=prv;
                }
                size--;
                return true;
            }
            else
            {
                prv=prv.next;
                cur=cur.next;
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        SinglyLL mylis=new SinglyLL();
        mylis.insertAtHead(1);
        mylis.insertAtHead(2);
        mylis.insertAtHead(3);

        mylis.insertAtTail(4);
        mylis.insertAtTail(5);
        mylis.insertAtTail(6);

        mylis.insertAtPos(1, 7);

        // mylis.printList();

        // System.out.println(mylis.search(10));
    }
}