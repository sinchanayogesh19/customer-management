package nceh.cms1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import nceh.cms1.utilities.MySqlConnection;

public class Cms implements cusinterface {
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		
	}

	@Override
	public void addCust() throws ClassNotFoundException, SQLException {
		String sqlinsert="insert into customer values(?,?,?)";
		Connection con=MySqlConnection.getConnection();
		PreparedStatement st=con.prepareStatement(sqlinsert);
		System.out.println("Connected");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Customer Id");
		int cusId=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Customer name");
		String cusName=sc.nextLine();
		System.out.println("Enter the Customer contact");
		int cusContact=sc.nextInt();
		sc.nextLine();
		st.setInt(1, cusId);
		st.setString(2, cusName);
		st.setInt(3, cusContact);
		st.executeUpdate();
	}
		
	

	@Override
	public void searchCust() throws ClassNotFoundException, SQLException {
		String sql="select * from customer where cusId=?";
		Connection con=MySqlConnection.getConnection();
		System.out.println("Enter the Id:");
		int cusId=sc.nextInt();
		sc.nextLine();
		PreparedStatement st=con.prepareStatement(sql);
		st.setInt(1, cusId);
		ResultSet rs=st.executeQuery();
		System.out.println(rs);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "+ rs.getInt(3));
		}
		
	}

	@Override
	public void deleteCust() throws ClassNotFoundException, SQLException {
		System.out.println("Enter customer id to be deleted");
		String cusId=sc.next();
		sc.nextLine();
		Connection con=MySqlConnection.getConnection();
		String sqlUpdate="DELETE FROM customer WHERE cusID=?";
		PreparedStatement st=con.prepareStatement(sqlUpdate);
		st.setString(1, cusId);
		int rs=st.executeUpdate();
		if(rs>0) {
			System.out.println("Customer is deleted\n");
		}
		else
		{
			System.out.println(" ");
		}	
	}

	@Override
	public void update() throws ClassNotFoundException, SQLException {
		Connection con=MySqlConnection.getConnection();
		String update="SET SQL_SAFE_UPDATES=0";
		PreparedStatement st=con.prepareStatement(update);
		String sql="UPDATE customer SET cusName=?,cusContact=? where cusId=?";
		System.out.println("Enter name to be updated");
		String name=sc.nextLine();
		System.out.println("Enter contact to be updated");
		String cont=sc.nextLine();
		System.out.println("Enter the ID value:");
		int cusId=sc.nextInt();
		sc.nextLine();
		PreparedStatement st1=con.prepareStatement(sql);
		st1.setString(1,name);
		st1.setString(2, cont);
		st1.setInt(3, cusId);
		
		int n=st1.executeUpdate();
		
	}

	@Override
	public void display() throws ClassNotFoundException, SQLException {
		Connection con=MySqlConnection.getConnection();
		String sql="select * from customer";
		PreparedStatement st=con.prepareStatement(sql);
		ResultSet rs=st.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "+ rs.getInt(3));
		}
		System.out.println();
	}

}
