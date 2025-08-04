package nceh.cms1;

import java.sql.SQLException;

public interface cusinterface {
	void addCust() throws ClassNotFoundException, SQLException;
	void display() throws ClassNotFoundException, SQLException;
	void searchCust() throws ClassNotFoundException, SQLException;
	void update() throws ClassNotFoundException, SQLException;
	void deleteCust() throws ClassNotFoundException, SQLException;

}
