import Adapter.UniversitySystemApp;
import BuilderEx.UserApp;
import ChainOfResponsibility.StudentRequestApp;
import Decorator.BasicStudentApp;
import Proxy.GradeServiceApp;
import Strategy.StrategyApp;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainApp {

    public void run() {
        int choice = 0;
        Scanner in = new Scanner(System.in);
        System.out.print("""
                             \s
                !Демонострация!
                Введите число:
                1 -  Стратегия
                2 - Цепочка обязанностей
                3 - Билдер
                4 - Прокси
                5 - Декоратор
                6 - Адаптер
                0 - Завершение работы
               \s
                Ввод:\s""");
        try {
            choice = in.nextInt();
        } catch (Throwable e) {
            System.out.println("Ошибка: введено что-то не то!");
        }
        switch (choice) {
            case 0:
                break;
            case 1:
                StrategyApp.strategyApp();
                run();
            case 2:
                StudentRequestApp.studentRequestApp();
                run();
            case 3:
                UserApp.userApp();
                run();
            case 4:
                GradeServiceApp.gradeServiceApp();
                run();
            case 5:
                BasicStudentApp.basicStudentApp();
                run();;
            case 6:
                UniversitySystemApp.universitySystemApp();
                run();
            default:
                System.out.println("Неверный ввод!\n");
                run();
        }
    }
}
