public class UniversitySystem {

    private StudentList students;         // students
    private RegistrationQueue requests;   // registration requests
    private DropStack drops ;             // dropped courses

    public UniversitySystem(){             // constructor of universitySystem
        students = new StudentList();
        requests = new RegistrationQueue() ;
        drops = new DropStack();
    }

    // adds students to the list
    public void addStudent(Student student){
        if(student == null){
            return;
        }
        students.addStudent(student);
    }
    // adds the request to the queue
    public void addRegistrationRequest(RegistrationRequest request){
        if(request == null){
            return ;
        }
        // if the student isn't in the list
        if(students.findStudent(request.getStudentId()) == null){
            System.out.println("Request rejected: no student with ID " + request.getStudentId());
            return ;
        }
        requests.enqueue(request);
    }

    // adding a course drop record to the stack
    public void addDropRecord(DropRecord record){
        if(record == null){
            return;
        }
        // if the student isn't in the list
        if(students.findStudent(record.getStudentId()) == null){
            System.out.println("Drop rejected: no student with Id" + record.getStudentId());
            return;
        }
        drops.push(record) ;
    }

    //  ( FIFO ) it processes the first request on the queue
    public void processRegistrationRequest(){
        RegistrationRequest request = requests.dequeue() ;
        if(request != null){
            System.out.println("Processed: " + request);
        }
    }

    // print list, queue, stack
    public void printSystemState(){
        System.out.println();
        System.out.println("--- Students (Linked List) ---");
        students.printList();

        System.out.println();
        System.out.println("--- Registration Requests (Queue) ---");
        requests.printQueue();

        System.out.println();
        System.out.println("--- Drop Records (Stack) ---");
        drops.printStack();
    }

    // sorts from largest to smallest by gpa
    public void sortAndPrintStudents(){
        students.sortByGpa();
        System.out.println();
        System.out.println("--- Students Sorted by GPA ---");
        students.printList();
    }

}
