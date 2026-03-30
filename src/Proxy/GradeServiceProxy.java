package Proxy;

public class GradeServiceProxy implements GradeService {

    private RealGradeService realService;

    public GradeServiceProxy() {
        this.realService = new RealGradeService();
    }

    @Override
    public void showGrades(String studentName, String requesterRole) {

        if (requesterRole.equals("TEACHER") ||
                requesterRole.equals(studentName)) {

            System.out.println("Доступ разрешён");
            realService.showGrades(studentName, requesterRole);

        } else {
            System.out.println("Доступ запрещён");
        }
    }
}
