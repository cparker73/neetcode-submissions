class LinkedList 
{
    private static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            next = null;
        }
    }
    private Node head;
    private int length;

    public LinkedList(){}
    public LinkedList(int data) 
    {
        head = new Node(data);
        length = 1;
    }

    public int get(int index) 
    {
        if (index < 0 || index > length - 1)
        {
            return -1;
        }

        Node curr = head;
        int count = 0;
        while(count != index)
        {
            curr = curr.next;
            count++;
        }

        return curr.data;  
    }

    public void insertHead(int val) 
    {
        Node temp = new Node(val);
        temp.next = head;
        head = temp;

        length++;    
    }

    public void insertTail(int val) 
    {
        if (length == 0)
        {
            head = new Node(val);
            length++;
            return;
        } 

        Node curr = head;
        while(curr.next != null)
        {
            curr = curr.next;
        }

        curr.next = new Node(val);
        length++;
    }

    public boolean remove(int index) 
    {
        if (index < 0 || index > length - 1) return false;

        if (index == 0)
        {
            head = head.next;
            length--;
            return true;
        }

        Node curr = head;
        int count = 0;

        while (count != index - 1)
        {
            curr = curr.next;
            count++;
        }

        curr.next = curr.next.next;
        length--;

        return true;
    }

    public ArrayList<Integer> getValues() 
    {
        ArrayList<Integer> values = new ArrayList<>();
        
        Node curr = head;
        while(curr != null)
        {
            values.add(curr.data);
            curr = curr.next;
        }

        return values;
    }

    public int getLength()
    {
        return length;
    }
}
