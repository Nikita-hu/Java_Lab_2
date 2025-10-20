import java.util.Scanner;
import java.io.UnsupportedEncodingException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1.1 \n1.3 \n2.1 \n3.3 \n4.8 \n5.5 \nВыбери тему задачи: ");
        String theme = scanner.nextLine();
        switch (theme) {
            case "1.1":
                System.out.println("Введите точку X1: ");
                int x1 = scanner.nextInt();

                System.out.println("Введите точку Y1: ");
                int y1 = scanner.nextInt();

                System.out.println("Введите точку X2: ");
                int x2 = scanner.nextInt();

                System.out.println("Введите точку Y2: ");
                int y2 = scanner.nextInt();

                System.out.println("Введите точку X3: ");
                int x3 = scanner.nextInt();

                System.out.println("Введите точку Y3: ");
                int y3 = scanner.nextInt();

                Point point1 = new Point(x1, y1);
                Point point2 = new Point(x2, y2);
                Point point3 = new Point(x3, y3);

                System.out.println("1 точка: " + point1);
                System.out.println("2 точка: " + point2);
                System.out.println("3 точка: " + point3);
                break;

            case "1.3":

                System.out.println("Введите фамилию: ");
                String surname = scanner.nextLine();

                System.out.println("Введите имя: ");
                String name = scanner.nextLine();

                System.out.println("Введите отчество: ");
                String patronymic = scanner.nextLine();

                FCs fcsObject = new FCs(
                        surname.isEmpty() ? null : surname,
                        name.isEmpty() ? null : name,
                        patronymic.isEmpty() ? null : patronymic);

                System.out.println(fcsObject);

                break;

            case "5.5":

                Fraction f1 = new Fraction(1, 5);
                Fraction f2 = new Fraction(3, 9);
                Fraction f3 = new Fraction(5, 9);
                Fraction f4 = new Fraction(2, 4);
                Fraction result = f1.sumFr(f2).div(f3).subtract(f4);
                System.out.println("Результат: " + result);
                break;

            case "2.1":

                Point1 start1 = new Point1(1, 3);
                Point1 end1 = new Point1(23, 8);
                Line line1 = new Line(start1, end1);

                Point1 start2 = new Point1(5, 10);
                Point1 end2 = new Point1(25, 10);
                Line line2 = new Line(start2, end2);

                Line line3 = new Line(line1.getStart(), line2.getEnd());

             
                System.out.println("Линия 1: " + line1);
                System.out.println("Линия 2: " + line2);
                System.out.println("Линия 3: " + line3);

                line1.getStart().setX(100);
                line1.getStart().setY(200);
                line2.getEnd().setX(300);
                line2.getEnd().setY(400);

                System.out.println("После изменения line1 и line2");
                System.out.println("Линия 1: " + line1);
                System.out.println("Линия 2: " + line2);
                System.out.println("Линия 3: " + line3);

                line1.setStart(new Point1(50, 60));
                line1.setEnd(new Point1(70, 80));

                System.out.println("После создания новых точек для line1");
                System.out.println("Линия 1: " + line1);
                System.out.println("Линия 2: " + line2);
                System.out.println("Линия 3: " + line3);
                break;

            default:
                System.out.println("Нет такой темы!");
        }
        scanner.close();
    }
}
