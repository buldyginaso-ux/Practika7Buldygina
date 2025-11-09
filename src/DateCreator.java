import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class DateCreator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год: ");
        int year = scanner.nextInt();

        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Введите число: ");
        int day = scanner.nextInt();

        System.out.print("Введите часы (0-23): ");
        int hours = scanner.nextInt();

        System.out.print("Введите минуты (0-59): ");
        int minutes = scanner.nextInt();

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hours, minutes, 0);
        Date date = calendar.getTime();

        Calendar userCalendar = Calendar.getInstance();
        userCalendar.set(year, month - 1, day, hours, minutes, 0);

        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm");

        System.out.println("Объект Date: " + formatter.format(date));
        System.out.println("Объект Calendar: " + formatter.format(userCalendar.getTime()));

        System.out.println("Год: " + userCalendar.get(Calendar.YEAR));
        System.out.println("Месяц: " + (userCalendar.get(Calendar.MONTH) + 1));
        System.out.println("День: " + userCalendar.get(Calendar.DAY_OF_MONTH));
        System.out.println("Часы: " + userCalendar.get(Calendar.HOUR_OF_DAY));
        System.out.println("Минуты: " + userCalendar.get(Calendar.MINUTE));

        scanner.close();
    }
}
