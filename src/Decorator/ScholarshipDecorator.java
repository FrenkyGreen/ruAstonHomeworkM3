package Decorator;

public class ScholarshipDecorator extends StudentDecorator {

    public ScholarshipDecorator(Student student) {
        super(student);
    }

    @Override
    public String getDescription() {
        return student.getDescription() + " + получает стипендию";
    }

    @Override
    public int getCost() {
        return student.getCost() - 200000;
    }
}
