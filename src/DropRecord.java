// a record of having a single course remaining
public class DropRecord {
    private int studentId;      // student ID
    private String courseCode;  // abandoned course code
    private long dropTime ;     // time ro drop the course

    public DropRecord(int studentId, String courseCode, long dropTime){   // constructor of DropRecord
        this.studentId = studentId ;
        this.courseCode = courseCode ;
        this.dropTime = dropTime;
    }

    // getter methods
    public int getStudentId(){
        return studentId ;
    }
    public String getCourseCode(){
        return courseCode ;
    }

    public long getDropTime() {
        return dropTime;
    }

    //printing of the screen
    @Override
    public String toString(){
        return "Student ID: " + studentId + " | Course: " + courseCode + " | Drop Time: " + dropTime ;
    }
}
