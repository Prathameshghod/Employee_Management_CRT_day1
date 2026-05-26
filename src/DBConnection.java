import java.sql.*;

public class DBConnection{
	static final String URL="jdbc:postgresql://localhost:5432/company";
	static final String USER="postgres";
	static final String PASSWORD="root";
	
	public static Connection getConnection() {
		Connection con=null;
		try {
			Class.forName("org.postgresql.Driver");
			con=DriverManager.getConnection(URL,USER,PASSWORD);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}