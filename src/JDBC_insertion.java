import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC_insertion {
	public static void main(String[] args) throws Exception{
		Connection con=DBConn.getConn(); //accessing conn from DBconn
		Statement stmt=con.createStatement(); // statement to transfer data from dbms to java
		Scanner sc=new Scanner(System.in); //for user input
		
		//taking user input
		System.out.println("Enter empId:");
		String empId=sc.nextLine();
	
		System.out.println("Enter empName:");
		String empName=sc.nextLine();
		
		System.out.println("Enter department:");
		String dept=sc.nextLine();
		
		System.out.println("Enter salary:");
		double sal=sc.nextDouble();
		
		int i=stmt.executeUpdate("INSERT INTO emp(empId,empName,dept,sal) VALUES ('" +empId+ "','" +empName+ "','" +dept+ "'," +sal+ ")");
		
		//output message
		if(i==1) {
			System.out.println("Record inserted successfully;");
		}else {
			System.out.println("Insertion failed.");
		}
		
		//closing resources
		stmt.close();
		con.close();
		sc.close();
		
	}
}
