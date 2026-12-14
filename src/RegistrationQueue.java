public class RegistrationQueue {
    private static class Node{   // it keeps a node of linked list, a request and referans to the next node
        RegistrationRequest data ;
        Node next ;
        Node(RegistrationRequest data){
            this.data = data ;
            this.next = null ;
        }
    }
    private Node front ;
    private Node rear ;
    private int size ;

    public RegistrationQueue(){  // constructor, create a new empty queue
        front = null ;
        rear = null ;
        size = 0 ;
    }

    public void enqueue(RegistrationRequest request){  //  adds te new  registration request to the end of the queue
        Node newNode = new Node(request);
        if(rear == null){
            front = newNode ;
            rear = newNode ;
        }else{
            rear.next = newNode ;
            rear = newNode ;
        }
        size++ ;
    }

    public RegistrationRequest dequeue(){  // removes and returns the item at the top the queue
        if(front == null){
            System.out.println("Queue is empty ") ;
            return null ;
        }
        RegistrationRequest result = front.data ;
        front = front.next ;
        if(front == null){
            rear = null ;
        }
        size-- ;
        return result ;
    }

    public int size(){  // number of the request of the queue
        return size ;
    }
    public boolean isEmpty(){
        return size == 0 ;
    }
    public void printQueue(){   //printlist requests on the screen
        if(isEmpty()){
            System.out.println("Queue is empty ");
            return ;
        }
        Node current = front ;
        int position = 1 ;
        while(current!= null){
            System.out.println(position +". " + current.data) ;
            current = current.next ;
            position++ ;
        }
    }

}
