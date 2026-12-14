public class Task1Test {
    public static void main(String[] args){
        StudentList list = new StudentList() ;
        // Add 5 student to the list
        Student s1 = new Student(101, "Sıla Bozkurt","Aeronaultical Engineering", 3.60,45);
        Student s2 = new Student(102, "Reyhan Macit","Computer Engineering",3.30,39);
        Student s3 = new Student(103,"Elif Gül Avcu","Software Engineering",3.50,52);
        Student s4 = new Student(104,"Hatice Eker","Electrical Engineering",2.90,40);
        Student s5 = new Student(105,"Bilge Gökmen", "Software Engineering", 2.60,46);

        list.addStudent(s1);
        list.addStudent(s2);
        list.addStudent(s3);
        list.addStudent(s4);
        list.addStudent(s5);

        //deleting by student id
        boolean deleted = list.removeStudent(103);
        System.out.println("Has student id 103 been deleted: " + deleted);

        // finding a student based on their id
        Student foundstudent = list.findStudent(100);
        if (foundstudent != null){
            System.out.println("Founded student: "+ foundstudent);
        }else{
            System.out.println("Student not found");
        }
        System.out.println("Current list of student");
        list.printList();
    }
}