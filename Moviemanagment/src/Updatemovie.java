import java.sql.*;
public class Updatemovie {
	public static void update() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/movie";
		String username = "root";
		String password = "1404";
		String query = "update section set name = 'avangers' where id =101";
		 Connection con = DriverManager.getConnection(url, username , password);
		 PreparedStatement pst = con.prepareStatement(query) ;
		 pst.executeUpdate();
		 con.close();
	}
	public static void main(String[] args) throws Exception {
		update();
		
	}
}
