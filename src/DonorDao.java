package dao;
import model.Donor;
import util.DBConnection;
import java.sql.*;
public class DonorDao
{
    public void addDonor(Donor donor)
    {
        String sql = "INSERT INTO donors(name, email) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, donor.getName());
            ps.setString(2, donor.getEmail());
            ps.executeUpdate();
        } catch (SQLException e)
        {
            e.printStackTrace();
        }
    }
    public void showDonors()
    {
        String sql = "SELECT * FROM donors";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql))
        {
            while (rs.next())
            {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("email")
                );
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }
}
