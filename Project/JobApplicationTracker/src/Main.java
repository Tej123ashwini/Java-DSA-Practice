import java.math.BigDecimal;
import java.sql.Date;

public class Main {

    public static void main(String[] args) {

        ApplicationDAO dao = new ApplicationDAO();

        dao.addApplication(
            "Google",
            "Java Developer",
            "Bangalore",
            new BigDecimal("800000"),
            "Applied",
            Date.valueOf("2026-12-06")
        );
    }
}