import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String fullName;
    private Date birthDate;

    public Student(String fullName, Date birthDate) {
        this.fullName = fullName;
        this.birthDate = birthDate;
    }

    public String getFormattedBirthDate(String formatType) {
        SimpleDateFormat formatter;

        switch (formatType.toLowerCase()) {
            case "short":
                formatter = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                formatter = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "full":
                formatter = new SimpleDateFormat("EEEE, d MMMM yyyy 'года'");
                break;
            default:
                formatter = new SimpleDateFormat("dd.MM.yyyy");
        }

        return formatter.format(birthDate);
    }

    public String toString() {
        return "Студент: " + fullName + ", дата рождения: " + getFormattedBirthDate("medium");
    }

    public String getFullName() {
        return fullName;
    }

    public Date getBirthDate() {
        return birthDate;
    }
}