package STACK;

public class LINKEDLISTimple {
    // Node class
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
            this.next = null;
        }
    }

    // Stack class
    public static class Stack{
        Node head = null;
        int size = 0;

        // Push operation
        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

           // Size of stack
        int size(){
            return size;
        }


        // Pop operation
        int pop(){
            if(head==null){
                System.out.println("Stack is empty");
                return -1;
            }
        int x = head.val;
        head = head.next;
        size--;
        return x;
    }

        // Peek operation
    int peek(){
        if(head==null){
            System.out.println("Stack is empty");
            return -1;
        }
        int x = head.val;
        return x;
    }

    // Is Empty
    boolean isEmpty(){
        if(size==0) return true;
        else return false;
    }

    //Display
    void display(){
        displayRec(head);
    }
    void displayRec(Node h){
        if(h==null) return;
         displayRec(h.next);
         System.out.println(h.val);
        }
    }

    public static void main(String[] args){
        Stack st = new Stack();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.size());
        st.display();
        System.out.println(st.isEmpty());
    }
}


