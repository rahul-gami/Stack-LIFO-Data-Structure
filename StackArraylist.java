//Stack using array list in java

import java.util.*;

class StackArraylist
{
  ArrayList<Integer> arr = new ArrayList<Integer>();
  
class Stack
  {
    public boolean isEmpty()
    {
      return arr.isEmpty();
    }

    void push(int data)
    {
      arr.add(0,data);
    }

    void pop()
    {
        if(isEmpty())
        {
            System.out.println("List is empry.");
        }
        else
        {
        arr.remove(0);
        }
    }

    void peek()
    {
      if(isEmpty())
        {
            System.out.println("List is empry.");
        }
        else
        {
         System.out.println(arr.get(0));
        }
    }
  }
    public static void main(String []args)
    {
         StackArraylist obj = new StackArraylist();
         Stack s = obj.new Stack();
         s.push(100);
         s.push(200);
         s.push(300);
         s.push(400);
         s.push(500);

         while(!s.isEmpty())
         {
           s.peek();
           s.pop();
         }
    }
}