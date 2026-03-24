public class Insertattail {

    static class DNode{
        int val;
        DNode next;
        DNode prev;

        DNode(int val){
            this.val = val;
        }
    }

    static class DLL{
        DNode head;
        DNode tail;
        int size;

        void display(){
           DNode temp = head;
           while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
           } 
           System.out.println();
        }

        void insertAtTail(int val){
        DNode temp = new DNode(val);
        if(size==0) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }

    void insertAtHead(int val){
        DNode temp = new DNode(val);
        if(size==0) head = tail = temp;
        else{
            temp.next = head;
            head.prev = temp;
            head = temp;
        } 
        size++;
    }

       void insertAtMiddle(int idx, int val){
        if(idx==0){
            insertAtHead(val);
            return;
        }
        if(idx==size){
            insertAtTail(val);
            return;
        }
        if(idx>size || idx<0){
            System.out.println("Invalid Index!!");
            return;
        }
        DNode temp = new DNode(val);
        DNode x = head;
        for(int i=1;i<=idx-1;i++){
                x = x.next;
            }
        DNode y = x.next;
            x.next = temp;
            temp.prev = x;

            y.prev = temp;
            temp.next = y;
            size++;
       }

       void deleteAtHead(){
        if(head==null) throw new Error("List is Empty");
        head = head.next;
        head.prev = null;
        size--;
       }

       void deleteAtTail(){
        if(size==0) throw new Error("List is Empty");
        tail = tail.prev;
        tail.next = null;
        size--;
       }

       void deleteAtAny(int idx){
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(idx==size-1){
            deleteAtTail();
            return;
        }
        if(idx<0 || idx>=size)
            throw new Error("Invalid Index");
            DNode temp = head;
            for(int i=1;i<=idx-1;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            temp = temp.next;
            temp.prev = temp.prev.prev;
            size--;
       }
    }


    public static void main(String[] args){
         DLL list = new DLL();
         list.display();
         list.insertAtTail(10);
         list.insertAtTail(20);
         list.insertAtTail(30);
         list.insertAtTail(40);
         list.insertAtTail(50); 
         list.display(); 
         list.insertAtTail(60); 
         list.display(); 
         System.out.println(list.size);
         list.insertAtHead(110); 
         list.display(); 
         list.insertAtMiddle(2,980);
         list.display(); 
         list.insertAtMiddle(6,90);
         list.display(); 
         list.deleteAtHead();
         list.display(); 
         list.deleteAtTail();
         list.display(); 
         list.deleteAtAny(3);
         list.display();
    }
}
