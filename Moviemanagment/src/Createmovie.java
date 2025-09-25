import java.sql.*;

public class Createmovie {

//	public  static void create() throws Exception {
//	
//	String url = "jdbc:mysql://127.0.0.1:3306/movie";
//	 String username = "root";
//	 String password = "1404";
	
//	 String query = "insert into section values(?,?)";
//	 String query2 = "update section set name = ? where id = ?";
//	 
//try {	 
//	 Connection con = DriverManager.getConnection(url, username, password);
//	 con.setAutoCommit(false);
//try {
//	 PreparedStatement pst = con.prepareStatement(query) ;
//	 pst.setInt(1, 103);
//	 pst.setString(2, "hitt");
//	 pst.executeUpdate();
//	 
//	 PreparedStatement pst2 = con.prepareStatement(query) ;
//	 pst2.setInt(1, 103);
//	 pst2.setString(2, "lik king");
//	 pst2.executeUpdate();
//	 con.commit();
//	 System.out.println("trasaction sucessful");
//}catch(Exception e) {
//	con.rollback();
//	System.out.println("transaction filed");
//}finally {
//	con.setAutoCommit(true);
//}
//}catch (Exception e) {
//	e.printStackTrace();
//
// Connection con = DriverManager.getConnection(url, username, password);
// con.setAutoCommit(false);
// 
// try (Statement st = con.createStatement()){
//	 st.addBatch("insert into section values(104,'snowwhite')");
//	 st.addBatch("insert into section values (105,'cindralla')");
//	 st.addBatch("insert into section values (106,'bb')");
//	 
//	 int [] results = st.executeBatch();
//	 con.commit();
//	 System.out.println("Batch executed sucessfully :" + results.length);
//	 
// }catch(Exception e) {
//	 con.rollback();
//	 e.printStackTrace();
// }finally {
//	 con.setAutoCommit(true);
//	 con.close();
// }
// }
//  public static void main(String[] args) throws Exception {
//	create();
//	}
//}
		public static void create() throws Exception {	
		 String url = "jdbc:mysql://127.0.0.1:3306/bank";
		 String username = "root";
	     String password = "1404";
	     
	     try {	 
	    	 Connection con = DriverManager.getConnection(url, username, password);
	    	 con.setAutoCommit(false);
	     
	    	 try {
	    		 String debit = "Update accounts set balance = ? where name=?";		 
	    	 PreparedStatement pst = con.prepareStatement(debit) ;
	    	 pst.setDouble(1, 1000);
	    	 pst.setString(2, "ravi");
    		int row1 = pst.executeUpdate();
    		 
    		     String credit = "Update accounts set balance = ? where name=?";	
    		 PreparedStatement pst2 = con.prepareStatement(credit) ;
    		 pst2.setDouble(1, 1000);	    		
    		 pst2.setString(2, "arun");
    		int row2 = pst2.executeUpdate();
    	
    		 if(row1 > 0 && row2 > 0 ){
    			 con.commit();
    			 System.out.println("transaction sucessful");
    		 }else {
    			 con.rollback();
    			 System.out.println("transaction filed");
    		 }}
    		 catch(Exception e) {
	    		 con.rollback();
	    		 e.printStackTrace();
	    	 } finally {
	    		 con.setAutoCommit(true);
	    		 con.close();
	    		 }
	    	 }catch(Exception e) {
	    		 e.printStackTrace();
	    		 }
	    	}
           
	          public static void main(String[] args) throws Exception {
 	          create();
	          }
		     }

	          
	    
	    	 
	    	 
    		 
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     