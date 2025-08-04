package nceh.cms1;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.cj.MysqlConnection;

import nceh.cms1.utilities.MySqlConnection;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
    	Cms c = new Cms();
    	Scanner sc = new Scanner(System.in);
    	while(true)
    	{
    	System.out.println("Enter 1 : add Customer\n Enter 2: Search Customer\n Enter 3:Display\n Enter 4:Update\n Enter 5:Delete\n");
    	int ch= sc.nextInt();
    	switch (ch) {
    	case 1:
    	{
    		c.addCust();
    		break;
    	}
    	case 2:
    	{
    		c.searchCust();
    		break;
    	}
    	case 3:{
    		c.display();
    		break;
    	}
    	case 4:{
    		c.update();
    		break;
    	}
    	case 5:{
    		c.deleteCust();
    		break;
    	}
    	default:
    		System.out.println("Enter correct option");
    	}
    }
    }

	

	
}
