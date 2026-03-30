package ChainOfResponsibility;

public class DeanHandler extends RequestHandler{
    protected boolean canHandle(StudentRequest request) {
        return request.getRequestType().equals("retake_exam");
    }

    protected void process(StudentRequest request) {
        System.out.println("Декан разрешил пересдачу");
    }
}
