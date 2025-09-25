import java.sql.*;

//public class Metadata {
//public static void main(String[] args) throws  Exception {
//	 String url = "jdbc:mysql://127.0.0.1:3306/movie";
//	 String username = "root";
//     String password = "1404";
//     Connection con = DriverManager.getConnection(url, username, password);
//     DatabaseMetaData dbm = con.getMetaData();
//     
//     System.out.println("Database Name"+ dbm.getDatabaseProductName());
//     System.out.println("Version" + dbm.getDatabaseProductVersion());
//     System.out.println("Driver name" + dbm.getDriverName());
//     System.out.println("Version" + dbm.getDriverVersion());
//}
//}



//public class Metadata {
//public static void main(String[] args) throws  Exception {
//	 String url = "jdbc:mysql://127.0.0.1:3306/movie";
//	 String username = "root";
//     String password = "1404";
//     String query = "select * from section";
//     Connection con = DriverManager.getConnection(url, username, password);
//     Statement st =  con.createStatement();
//     ResultSet rt = st.executeQuery(query);
//     
//     ResultSetMetaData rsmd = rt.getMetaData();
//     int columncount = rsmd.getColumnCount();
//     System.out.println("number of columns"+ columncount);
//     
//     
//     for(int i=1;i<=columncount;i++) {
//    	 System.out.println("column"+ i +":"+ rsmd.getColumnName(i)+ "("+ rsmd.getColumnTypeName(i)+ ")");
//     }
//     
//     
//     
//     
//}
//}