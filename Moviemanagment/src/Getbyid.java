import java.sql.PreparedStatement;

import java.sql.*;
public class Getbyid {
	public static void getbyid() throws Exception {
		String url = "jdbc:mysql://127.0.0.1:3306/movie";
		String username = "root";
		String password = "1404";
		String query = "select * from movie.section where id = 102";
		 Connection con = DriverManager.getConnection(url, username , password);
		 Statement st = con.createStatement();
		 ResultSet rs = st.executeQuery(query);
		 while(rs.next()) {
			 System.out.println("section id"+ rs.getInt(1));
			 System.out.println("section name" + rs.getString(2));

}		 
}
	public static void main(String[] args)throws Exception {
		getbyid();
	}
}