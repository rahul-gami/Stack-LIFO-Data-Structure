
//Linked List Stack Concept..

public class StackLinkedlist
{
    public static class Node
    {
     int data;
     Node next;
     Node(int data)
     {
        this.data=data;
        next=null;
     }
    }

    static class Stack
    {
       Node head;
      public boolean isEmpty()
        {
            return head==null;
        }
      
      void push(int data)
      {
        Node newnode = new Node(data);
        if(isEmpty())
        {
            head=newnode;
        }
        else
        {
            newnode.next=head;
            head=newnode;
        }
      }

      void pop()
      {
        if(isEmpty())
        {
           System.out.println("List is empty.");
        }
        else if(head.next==null){
           head=null;
        }
        else
        {
            head=head.next;
        }
      }

      void peek()
      {
        if(isEmpty())
        {
            System.out.println("List is empty.");
        }
        else{
            System.out.println(head.data);
            }
      }
    }
   public static void main(String[] args) 
   {
       Stack s = new Stack();
       s.push(1);
       s.push(2);
       s.push(3);
       s.push(4);
      
       while(!s.isEmpty())
       {
         s.peek();
         s.pop();
       }
   }
}