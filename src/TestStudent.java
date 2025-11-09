import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class TestStudent {
    public static void main(String[] args) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
            Date birthDate = dateFormat.parse("15.05.2000");

            Student student = new Student("Петров Алексей", birthDate);

            System.out.println(student.toString());
            System.out.println("Короткий формат: " + student.getFormattedBirthDate("short"));
            System.out.println("Средний формат: " + student.getFormattedBirthDate("medium"));
            System.out.println("Полный формат: " + student.getFormattedBirthDate("full"));

        } catch (ParseException e) {
            System.out.println("Ошибка при создании даты рождения");
        }
    }
}