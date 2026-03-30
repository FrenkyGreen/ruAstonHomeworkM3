package ChainOfResponsibility;

public abstract class RequestHandler {
    protected RequestHandler nextHandler;

    public void setNext(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void handle(StudentRequest request) {
        if (canHandle(request)) {
            process(request);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        } else {
            System.out.println("Запрос никто не обработал");
        }
    }

    protected abstract boolean canHandle(StudentRequest request);
    protected abstract void process(StudentRequest request);
}
