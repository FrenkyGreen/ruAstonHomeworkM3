package ChainOfResponsibility;

public class StudentRequest {
    private String studentName;
    private String requestType;

    public StudentRequest(String studentName, String requestType) {
        this.studentName = studentName;
        this.requestType = requestType;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getRequestType() {
        return requestType;
    }
}
