package Proxy;

public class GradeServiceApp {

    public static void gradeServiceApp() {

        GradeService service = new GradeServiceProxy();

        service.showGrades("Константин", "Константин"); // студент
        service.showGrades("Константин", "TEACHER");  // преподаватель
        service.showGrades("Константин", "Джабраил");   // другой студент
    }
}