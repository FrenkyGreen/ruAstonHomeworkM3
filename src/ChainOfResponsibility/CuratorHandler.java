package ChainOfResponsibility;

public class CuratorHandler extends RequestHandler{
    protected boolean canHandle(StudentRequest request) {
        return request.getRequestType().equals("schedule_problem");
    }

    protected void process(StudentRequest request) {
        System.out.println("Куратор решил проблему расписания");
    }
}
