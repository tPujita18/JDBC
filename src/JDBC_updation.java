import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC_updation {
	public static void main(String[] args) throws Exception{
		//connect to db
		Connection con=DBConn.getConn();
		Statement stmt=con.createStatement();
		Scanner sc=new Scanner(System.in);
		//get empid and new salary from user
		System.out.println("Enter empId to update:");
		String empId=sc.nextLine();
		System.out.println("enter new salary:");
		double newSal=sc.nextDouble();
		
		//build and execute update query
		int rowsAffected=stmt.executeUpdate("UPDATE emp SET sal =" +newSal + "WHERE empId= '"+ empId+"'");
	
		//show result
		if(rowsAffected>0) {
			System.out.println("Record updated succesfully.");
		}
		else {
			System.out.println("employee ID not found.Update failed");
		}
		
		//close connections
		stmt.close();
		con.close();
		sc.close();
	
	}

}
