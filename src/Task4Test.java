public class Task4Test {
    public static void main(String[] args){
        UniversitySystem system = new UniversitySystem();

        // we are adding 10 students
        system.addStudent(new Student(101, "Sıla Bozkurt", "Aeronaultical Engineering", 3.60, 45));
        system.addStudent(new Student(102, "Reyhan Macit", "Computer Engineering", 3.30, 39));
        system.addStudent(new Student(103, "Elif Gül Avcu", "Software Engineering", 3.50, 52));
        system.addStudent(new Student(104, "Hatice Eker", "Electrical Engineering", 2.90, 40));
        system.addStudent(new Student(105, "Bilge Gökmen", "Software Engineering", 2.60, 46));
        system.addStudent(new Student(106, "Fatih Avcu" ,"Computer Engineering", 3.80, 60));
        system.addStudent(new Student(107, "Şüheda Yavuç", "Civil Engineering", 2.40, 33));
        system.addStudent(new Student(108, "Sude Yavaş", "Software Engineering", 3.10, 48));
        system.addStudent(new Student(109, "Yasemin Yılmaz", "Mechanical Engineering", 2.75, 36));
        system.addStudent(new Student(110, "Ziya Baran", "Electrical Engineering", 3.10, 55));

        // there are 5 registration requests
        system.addRegistrationRequest(new RegistrationRequest(101, "SENG211", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(102, "CENG201", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(103, "SENG213", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(104, "MAT221", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(105, "PHY101", System.currentTimeMillis()));

        // Student not in the list
        system.addRegistrationRequest(new RegistrationRequest(555,"SENG211", System.currentTimeMillis()));

        // record od 2 drop courses
        system.addDropRecord(new DropRecord(106, "MAT201",System.currentTimeMillis()));
        system.addDropRecord(new DropRecord(107, "PHY102",System.currentTimeMillis()));

        System.out.println("\n ---Processing 4 Requests ---");
        for(int i = 0 ; i<4 ; i++){
            system.processRegistrationRequest();  // processing 4 requests
        }

        System.out.println("\n ---- FINAL SYSTEM STATE ----");
        system.printSystemState(); // final situation

        system.sortAndPrintStudents(); // GPA order

    }
}
