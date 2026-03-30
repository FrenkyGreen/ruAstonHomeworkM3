package ChainOfResponsibility;

public class TeacherHandler extends RequestHandler{
    protected boolean canHandle(StudentRequest request) {
        return request.getRequestType().equals("exam_question");
    }

    protected void process(StudentRequest request) {
        System.out.println("Преподаватель помог студенту "
                + request.getStudentName());
    }
}
