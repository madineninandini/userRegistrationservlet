package p1;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterDAO {
	public int k=0;
	public int register(UserBean ub) {
	try {
	Connection con=DBConnection.getCon();
	PreparedStatement ps=con.prepareStatement

	("insert into UserReg52 values(?,?,?,?,?,?,?)");

	ps.setString(1,ub.getuName());
	ps.setString(2,ub.getpWord());
	ps.setString(3, ub.getfName());
	ps.setString(4, ub.getlName());
	ps.setLong(5, ub.getPhNo());
	ps.setString(6, ub.getAddr());
	ps.setString(7, ub.getmId());
	k=ps.executeUpdate();
	}catch(Exception e) {e.printStackTrace();}
	return k;
	}
	}

