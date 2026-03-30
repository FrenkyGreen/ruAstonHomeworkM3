package Decorator;

public class DormitoryDecorator extends StudentDecorator {

    public DormitoryDecorator(Student student) {
        super(student);
    }

    @Override
    public String getDescription() {
        return student.getDescription() + " + живёт в общежитии";
    }

    @Override
    public int getCost() {
        return student.getCost() + 15000;
    }
}
