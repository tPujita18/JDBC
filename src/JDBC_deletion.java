import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC_deletion {
	public static void main(String[] args) throws Exception{
		//connect to db
		Connection con=DBConn.getConn();
		Statement stmt=con.createStatement();
		Scanner sc=new Scanner(System.in);
		//get empid and new salary from user
		System.out.println("Enter empId to delete:");
		String empId=sc.nextLine();
		
		
		
		int rowsAffected=stmt.executeUpdate("DELETE from emp WHERE empId= '"+ empId+"'");
	
		//show result
		if(rowsAffected>0) {
			System.out.println("Record deleted succesfully.");
		}
		else {
			System.out.println("employee ID not found.delete failed");
		}
		
		//close connections
		stmt.close();
		con.close();
		sc.close();
	
	}

}


