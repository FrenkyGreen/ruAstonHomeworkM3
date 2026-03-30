package Decorator;

public class BasicStudent implements Student {

    @Override
    public String getDescription() {
        return "Обычный студент";
    }

    @Override
    public int getCost() {
        return 280000;
    }
}