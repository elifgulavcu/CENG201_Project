public class Student {         // class that holds student information
    private int studentId ;
    private String name ;
    private String department ;
    private double gpa ;
    private int completedCredits ;

    public Student(int studentId, String name, String department, double gpa, int completedCredits){   // while creating a new student
        this. studentId = studentId ;
        this.name = name ;
        this.department = department ;
        this.gpa = gpa ;
        this.completedCredits = completedCredits ;
    }
    public int getStudentId(){
        return studentId ;
    }
    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name = name ;
    }
    public String getDepartment(){
        return department ;
    }
    public void setDepartment(String department){
        this.department = department ;
    }
    public double getGpa(){
        return gpa ;
    }
    public void setGpa(double gpa){
        this.gpa = gpa ;
    }
    public int getCompletedCredits(){
        return completedCredits;
    }
    public void setCompletedCredits(int completedCredits) {
        this.completedCredits = completedCredits;
    }

    @Override     // to display a student on the screen
    public String toString(){
        return "ID: " + studentId + " | Name: " + name +
                " | Department: "+ department + " | GPA: " + gpa +
                "| Credits: " + completedCredits ;
    }
}
