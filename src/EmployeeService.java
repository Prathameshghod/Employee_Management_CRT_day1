import java.sql.*;
public class EmployeeService {
	Connection con;
	public EmployeeService(Connection con) {
        this.con = con;
    }
	public void insert(int id,String name,String dept,double salary) {
		try {
			PreparedStatement pst =con.prepareStatement("INSERT INTO employee VALUES (?,?,?,?)");
			pst.setInt(1, id);
			pst.setString(2, name);
			pst.setString(3,dept);
			pst.setDouble(4,salary);
			
			pst.executeUpdate();
			System.out.println("Employee Inserted Successfully!");

            pst.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	 public void display() {

	        try {
	            PreparedStatement pst =con.prepareStatement("SELECT * FROM employee");
	            ResultSet rs = pst.executeQuery();
	            System.out.println("\nEmployee Records:");

	            while (rs.next()) {
	                System.out.println(
	                        rs.getInt("id") + " | " +rs.getString("name") + " | " +rs.getString("department") + " | " + rs.getDouble("salary"));
	            }
	            rs.close();
	            pst.close();

	        } catch (Exception e) {

	            e.printStackTrace();
	        }
	 }
}
