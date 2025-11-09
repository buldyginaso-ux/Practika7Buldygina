import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Scanner;

public class DateComparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

        Date currentDate = new Date();
        System.out.println("Текущая дата: " + dateFormat.format(currentDate));

        System.out.print("Введите дату для сравнения (дд.мм.гггг): ");
        String userInput = scanner.nextLine();

        try {
            Date userDate = dateFormat.parse(userInput);

            System.out.println("Введенная дата: " + dateFormat.format(userDate));
            System.out.println("Текущая дата: " + dateFormat.format(currentDate));

            if (userDate.equals(currentDate)) {
                System.out.println("Даты равны");
            } else if (userDate.before(currentDate)) {
                System.out.println("Введенная дата РАНЬШЕ текущей");
            } else {
                System.out.println("Введенная дата ПОЗЖЕ текущей");
            }

            long diff = currentDate.getTime() - userDate.getTime();
            long days = diff / (24 * 60 * 60 * 1000);
            System.out.println("Разница в днях: " + Math.abs(days));

        } catch (ParseException e) {
            System.out.println("Ошибка: неверный формат даты!");
        }

        scanner.close();
    }
}