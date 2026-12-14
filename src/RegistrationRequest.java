public class RegistrationRequest {  // A single lesson registration request
    private int studentId ;
    private String courseCode ;
    private long requestTime ;

    public RegistrationRequest(int studentId , String courseCode, long requestTime){   // constructor while creating a new registration request
        this.studentId = studentId ;
        this.courseCode = courseCode ;
        this.requestTime = requestTime ;
    }

    public int getStudentId(){ // returns the Id of the student who made the reguest
        return studentId ;
    }
    public String getCourseCode() { // return the code for the requested lesson
        return courseCode;
    }
    public long getRequestTime() { // return the time when the request was made
        return requestTime ;
    }

    @Override     // to display a request on the screen
    public String toString(){
        return "RegistrationRequest{ studentId=" + studentId +
                ", courseCode='" + courseCode + "'" +
                ", requestTime=" + requestTime + " }" ;
    }
}
