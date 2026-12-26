public class Task2Test {
    public static void main(String[] args){
        RegistrationQueue queue = new RegistrationQueue();

        // Add 8 registration request to the queue
        System.out.println(" ___ Adding 8 registration request ___") ;
        String[] courses = {"SENG211", "CENG201", "SENG213", "MAT221","MAT201", "PHY101", "PHY102" , "MAT102" };
        for(int i = 0; i < 8; i++){    // StudentId start from 1001 administered at 1 ms interval for to maintain the order
            RegistrationRequest req = new RegistrationRequest(1001 + i, courses[i], System.currentTimeMillis() + i);
            queue.enqueue(req);
            System.out.println("Enqueued: " + req);
        }
        System.out.println("Queue size: " + queue.size());

        // Those who arrive first should leave first
        System.out.println("\n___ rocessing (dequeue) 3 requests ___");
        for(int i = 0; i < 3; i++){
            RegistrationRequest processed = queue.dequeue();
            System.out.println("Processed: "+ processed);
        }

        // print the remaining queue
        System.out.println("\n___Remaining queue ___");
        System.out.println("Queue size: "+ queue.size());
        queue.printQueue();

    }

}
