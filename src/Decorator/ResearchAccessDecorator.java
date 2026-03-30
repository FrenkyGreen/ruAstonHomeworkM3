package Decorator;

public class ResearchAccessDecorator extends StudentDecorator {

    public ResearchAccessDecorator(Student student) {
        super(student);
    }

    @Override
    public String getDescription() {
        return student.getDescription() + " + расширенный доступ к курсам";
    }

    @Override
    public int getCost() {
        return student.getCost() + 100000;
    }
}
