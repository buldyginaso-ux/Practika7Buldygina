import java.util.Date;
import java.text.SimpleDateFormat;

public class DeveloperInfo {
    public static void main(String[] args) {
        String developerName = "Иванов Иван";

        Date startDate = new Date();
        System.out.println("Фамилия разработчика: " + developerName);
        System.out.println("Дата и время получения задания: " + startDate);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Date endDate = new Date();
        System.out.println("Дата и время сдачи задания: " + endDate);

        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        System.out.println("Форматированная дата получения: " + formatter.format(startDate));
        System.out.println("Форматированная дата сдачи: " + formatter.format(endDate));

        long difference = endDate.getTime() - startDate.getTime();
        System.out.println("Задание выполнено за: " + difference + " миллисекунд");
    }
}