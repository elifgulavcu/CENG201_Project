public class StudentList {
    private static class Node {    // it keeps the student at each node and address for the next node
        Student student ;
        Node next ;
        Node (Student student){
            this.student = student ;
            this.next = next ;
        }
    }
    private Node head ;

    public StudentList(){
        this.head = null ;
    }

    public void addStudent(Student s){   // adds te new student to the end of the list
        Node newNode = new Node(s);
        if ( head == null){
            head = newNode ;
            return ;
        }
        Node current = head ;
        while(current.next != null){
            current = current.next ;
        }
        current.next = newNode ;
    }

    public boolean removeStudent(int id) {  // removes a student from the list
        if (head == null) {
            return false;
        }
        if(head.student.getStudentId() == id){ // if a student is at the top of the list
            head = head.next ;
            return true ;
        }
        Node prev = head ;
        Node current = head.next ;
        while (current != null){
            if(current.student.getStudentId() == id){
                prev.next = current.next ;
                return true ;
            }
            prev = current ;
            current = current.next;
        }
        return false ;
    }

    public Student findStudent(int id){   // fins the student based on their ıd
        Node current = head ;
        while(current != null){
            if(current.student.getStudentId() == id){
                return current.student ;
            }
            current = current. next ;
        }
        return null ;
    }

    public void printList(){ //  printlist a student on the screen
        if(head == null){
            System.out.println("There is no student in list.");
            return ;
        }
        Node current = head ;
        System.out.print("First ---> ");
        while(current != null){
            System.out.println();
            System.out.print(current.student +" ----> ");
            current = current.next ;
        }
        System.out.println("END");
    }

    // sort the list by GPA
    public void sortByGpa(){
        head = mergeSort(head);
    }

    // merging lists
    private Node merge (Node a, Node b){
        if ( a == null)
            return b ;
        if(b == null)
            return a ;
        if(a.student.getGpa() >= b.student.getGpa()){
            a.next = merge(a.next, b);
            return a ;
        }else{
            b.next = merge(a, b.next);
            return b ;
        }
    }

    // first, divide in the list in two
    // second, sort the list
    private Node mergeSort(Node start){
        if(start == null || start.next == null) {
            return start ;
        }
        //found the middle
        Node slow = start ;
        Node fast = start.next ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
        }
        // divide in the middle
        Node second = slow.next ;
        slow.next = null ;
        // sort the two lists, then merging two lists
        return merge(mergeSort(start) , mergeSort(second)) ;
    }
}
