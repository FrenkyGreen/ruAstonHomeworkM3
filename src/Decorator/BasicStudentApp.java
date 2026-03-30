package Decorator;

public class BasicStudentApp {
    public static void basicStudentApp() {

        Student studentA = new BasicStudent();
        Student studentB = new BasicStudent();

        studentA = new ScholarshipDecorator(studentA);
        studentA = new DormitoryDecorator(studentA);
        studentA = new ResearchAccessDecorator(studentA);

        studentB = new DormitoryDecorator(studentB);

        System.out.println("studentA:");
        System.out.println(studentA.getDescription());
        System.out.println("Стоимость: " + studentA.getCost());

        System.out.println("studentB:");
        System.out.println(studentB.getDescription());
        System.out.println("Стоимость: " + studentB.getCost());
    }
}
