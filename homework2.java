import java.util.Scanner;

public class homework2 {
    static void main() {
        int score = 0;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Введите год в формате \"yyyy\"");
            int year = scanner.nextInt();
            System.out.println("Введи количество дней в этом году");
            int day = scanner.nextInt();
            int leapYear = 366;
            int ordinaryYear = 365;
            int correctDays;
            if (year % 400 == 0) {
                correctDays = leapYear;
            } else if (year % 100 == 0) {
                correctDays = ordinaryYear;
            } else if (year % 4 == 0) {
                correctDays = leapYear;
            } else {
                correctDays = ordinaryYear;
            }
            if (day == correctDays) {
                score++;
            } else {
                System.out.println("Неверно!  В этом году " + correctDays + " дней!");
                break;
            }

        }
        System.out.println("Количество очков: " + score);
    }
}