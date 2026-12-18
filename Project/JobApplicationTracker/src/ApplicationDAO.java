
import java.sql.ResultSet;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ApplicationDAO {

    public void addApplication(
            String companyName,
            String jobRole,
            String location,
            BigDecimal salary,
            String applicationStatus,
            Date appliedDate) {

        String sql = "INSERT INTO Applications " +
                "(company_name, job_role, location, salary, " +
                "application_status, applied_date) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        
public void viewApplications() {

    String sql = "SELECT * FROM Applications";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("===== JOB APPLICATIONS =====");

        // Retrieve records one by one
        while (rs.next()) {

            String companyName =
                    rs.getString("company_name");

            String jobRole =
                    rs.getString("job_role");

            String location =
                    rs.getString("location");

            String status =
                    rs.getString("application_status");

            // Display records
            System.out.println("Company: " + companyName);
            System.out.println("Job Role: " + jobRole);
            System.out.println("Location: " + location);
            System.out.println("Status: " + status);

            System.out.println("--------------------------");
        }

    } catch (SQLException e) {

        System.out.println("Error retrieving applications!");
        e.printStackTrace();
    }
}


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set values for placeholders
            ps.setString(1, companyName);
            ps.setString(2, jobRole);
            ps.setString(3, location);
            ps.setBigDecimal(4, salary);
            ps.setString(5, applicationStatus);
            ps.setDate(6, appliedDate);

            // Execute INSERT query
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application inserted successfully!");
            } else {
                System.out.println("Application insertion failed!");
            }

        } catch (SQLException e) {
            System.out.println("Error inserting application!");
            e.printStackTrace();
        }
    }
}
