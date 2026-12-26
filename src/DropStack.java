//stack - using a linked list
public class DropStack {
    private static class Node {
        DropRecord data ;
        Node next ;
        Node(DropRecord data){
            this.data = data ;
            this.next = null ;
        }
    }
    private Node top ;  // the topmost element
    private int size ;  // the number of elements

    public DropStack(){
        top = null ;
        size = 0 ;
    }
    // adds element from the top
    public void push(DropRecord record){
        if(record == null){
            return;
        }
        Node n = new Node(record);
        n.next = top;
        top = n;
        size++ ;
    }
    // removes the top element
    public DropRecord pop(){
        if(top == null){
            System.out.println("Stack is empty");
            return null ;
        }
        DropRecord removed= top.data ;
        top = top.next ;
        size-- ;
        return removed ;
    }
    // shows the top
    public DropRecord peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return null ;
        }
        return top.data ;
    }
    public int size(){
        return size ;
    }
    public boolean isEmpty(){
        return size == 0 ;
    }
    // print the stack
    public void printStack(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return ;
        }
        Node current = top ;
        int i = 1 ;
        while(current != null){
            System.out.println(i + ". "+ current.data);
            current= current.next ;
            i ++ ;
        }
    }
}
