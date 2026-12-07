import java.util.Scanner;

public class homework3 {
    public static void main(String[] args) {
        int earnings = 0;    // доходы
        int spendings = 0;   // расходы
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Выберите операцию и введите её значение \n" +
                    "1. Добавить новый доход \n" +
                            "2. Добавить новый расход\n"+
                    "3. Выбрать систему налогообложения\n"+
                    "Для завершения программмы напишите: end");
        String input = scanner.nextLine();
        if ("end".equals(input)) {
            break;
        }
        int operation = Integer.parseInt(input);
        switch (operation){
            case 1:
                System.out.println("Введите сумму дохода: ");
                String moneyStr = scanner.nextLine();
                int money = Integer.parseInt(moneyStr);
                earnings += money;
                break;
            case 2:
                System.out.println("Введите сумму расхода: ");
                String spendingsStr = scanner.nextLine();
                int spending = Integer.parseInt(spendingsStr);
                spendings += spending;
                break;
            case 3:
                int difference = taxEarnings(earnings) - taxEarningsMinusSpendings(earnings, spendings);
                if (difference < 0){
                    System.out.println("Доходы ИП: " + earnings);
                    System.out.println("Расходы ИП: " + spendings);
                    System.out.println("УСН доходы: " + taxEarnings(earnings));
                    System.out.println("УСН доход - расход: " + (taxEarningsMinusSpendings(earnings, spendings)));
                    System.out.println("Выгоднее: УСН доходы");
                    System.out.println("Экономия: " + Math.abs(difference));
                } else if (difference > 0){
                    System.out.println("Доходы ИП: " + earnings);
                    System.out.println("Расходы ИП: " + spendings);
                    System.out.println("УСН доходы: " + taxEarnings(earnings));
                    System.out.println("УСН доход - расход: " + taxEarningsMinusSpendings(earnings, spendings));
                    System.out.println("Выгоднее: УСН доход - расход");
                    System.out.println("Экономия: " + (difference));
                }else {
                    System.out.println("Доходы ИП: " + earnings);
                    System.out.println("Расходы ИП: " + spendings);
                    System.out.println("УСН доходы: " + taxEarnings(earnings));
                    System.out.println("УСН доход - расход: " + taxEarningsMinusSpendings(earnings, spendings));
                    System.out.println("Можете выбрать любую систему налогообложения");
                }
                break;
            default:
                System.out.println("Такой операции нет");
            }
        }

        System.out.println("Программа завершена!1");

        }
    public static int taxEarnings (int earnings) {
        int tax = earnings * 6 / 100;
        return tax;
    }
    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
    }

