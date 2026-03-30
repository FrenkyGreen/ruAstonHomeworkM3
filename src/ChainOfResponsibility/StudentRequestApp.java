package ChainOfResponsibility;

public class StudentRequestApp {
    public static void studentRequestApp() {

        RequestHandler teacher = new TeacherHandler();
        RequestHandler curator = new CuratorHandler();
        RequestHandler dean = new DeanHandler();

        teacher.setNext(curator);
        curator.setNext(dean);

        StudentRequest request =
                new StudentRequest("Константин", "retake_exam");

        teacher.handle(request);
    }
}
