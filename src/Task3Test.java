public class Task3Test {
    public static void main(String[]args) {
        DropStack stack = new DropStack();

        System.out.println(" _ADDİNG 5 DROP RECORDS_");

        // adding 5 drop courses records
        DropRecord r1 = new DropRecord(1001, "SENG211", System.currentTimeMillis());
        DropRecord r2 = new DropRecord(1002, "CENG201", System.currentTimeMillis() + 1);
        DropRecord r3 = new DropRecord(1003, "SENG213", System.currentTimeMillis() + 2);
        DropRecord r4 = new DropRecord(1004, "MAT221", System.currentTimeMillis() + 3);
        DropRecord r5 = new DropRecord(1005, "MAT201", System.currentTimeMillis() + 4);

        // add records to stack
        stack.push(r1);
        System.out.println("Added: " + r1);
        stack.push(r2) ;
        System.out.println("Added: " + r2);
        stack.push(r3) ;
        System.out.println("Added: " + r3);
        stack.push(r4);
        System.out.println("Added: " + r4);
        stack.push(r5);
        System.out.println("Added: " + r5);

        // topmost
        System.out.println("\n _PEEK_");
        DropRecord top = stack.peek();
        if(top != null){
            System.out.println("Top: " + top);
        }else{
            System.out.println("Top: null");
        }

        // remove 2 records from the top
        System.out.println("\n _POP 2 RECORDS_");
        DropRecord popped1 = stack.pop();
        System.out.println("Popped: " + popped1);
        DropRecord popped2 = stack.pop();
        System.out.println("Popped: " + popped2);

        // remaining records
        System.out.println("\n _REMAINING_");
        System.out.println("Size: " + stack.size());
        stack.printStack();
    }
}