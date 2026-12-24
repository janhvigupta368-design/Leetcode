class MyLinkedList {
    class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
            this.next=null;
        }
    }
    Node head;
    int  size;
    public MyLinkedList() {
        head=null;
        size=0;
    }
    
    public int get(int index) {
        if(index<0||index>=size){
            return -1;
        }
        Node temp=head;
        for(int i=0;i<index;i++){
             temp=temp.next;
        } 
        return temp.val;  
         }
    
    public void addAtHead(int val) {
      Node newNode=new Node(val);
       newNode.next=head;
       head=newNode;
       size++;
    }
    
    public void addAtTail(int val) {
       if(head==null){
          addAtHead(val);
          return;
       } 
       Node temp=head;
       while(temp.next!=null){
        temp=temp.next;
       }
       Node tailNode=new Node(val);
       temp.next=tailNode;
       size++;
    }
    
    public void addAtIndex(int index, int val) {
      if(index>size){
        return;
      } 
      if(index<=0){
        addAtHead(val);
        return;
      }
      if(index==size){
        addAtTail(val);
        return;
      } 
      Node curr=head;
      for(int i=0;i<index-1;i++){
        curr=curr.next;
      }
      Node forward=curr.next;
      Node newNode =new Node(val);
      curr.next=newNode;
      newNode.next=forward;
       size++;
     
    } 
    public void deleteAtIndex(int index) {
     if(index<0||index>=size){
        return;
     }  
     if(index==0){
        head=head.next;
        size--;
        return;
     } 
     Node curr = head;
            for (int i = 0; i < index - 1; i++) {
                curr = curr.next;
            }
           curr.next=curr.next.next;
        
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */