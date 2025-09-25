import java.sql.*;
public class Getmovie {
//	public static void get() throws Exception {
//		String url = "jdbc:mysql://127.0.0.1:3306/movie";
//		String username = "root";
//		String password = "1404";
//		String query = "select * from section";
//		 Connection con = DriverManager.getConnection(url, username , password);
//		 Statement st = con.createStatement();
//		 ResultSet rs = st.executeQuery(query);
//		 while(rs.next()) {
//			 System.out.println("section id" + rs.getInt(1));
//			 System.out.println("section name" + rs.getString(2));
//		 }	 
//	}
//	public static void main(String[] args) throws Exception {
//	 get();
//	 
//	}


public static void get() throws Exception {
	String url = "jdbc:mysql://127.0.0.1:3306/movie";
	String username = "root";
	String password = "1404";
	String query = "select * from section";
	 Connection con = DriverManager.getConnection(url, username , password);
	 Statement st = con.createStatement(
	    
	 ResultSet.TYPE_SCROLL_INSENSITIVE,
	 ResultSet.CONCUR_UPDATABLE
	 );
	 
	 ResultSet rs = st.executeQuery(query);
	 
	 if(rs.last()) {   
		 System.out.println("Last movie :"+ rs.getString("name"));
	 }
	 if(rs.first()) {
		 System.out.println("First movie : " + rs.getString("name"));
	 }
	 
	 if (rs.first()) {
		 rs.updateString("name", "tarzan");
		 rs.updateRow();
		 System.out.println("First row update");
		 
	 }
	 rs.moveToInsertRow();
	 rs.updateInt(1, 108);
	 rs.updateString("name", "list");
	 rs.insertRow();
	 

      if(rs.last()) {
    	  System.out.println("Deleted movie "+ rs.getString(1));
    	  rs.deleteRow();
    	  System.out.println("Row Deleted");
    	  con.close();
      }

}
   public static void main(String[] args) throws Exception {
    get();
   
   }
}