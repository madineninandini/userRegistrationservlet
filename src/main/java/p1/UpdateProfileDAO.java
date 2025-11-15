package p1;
import java.sql.*;


public class UpdateProfileDAO {
	public int k=0;
	public int update(UserBean ub) {
	try {
	Connection con=DBConnection.getCon();
	PreparedStatement ps=con.prepareStatement
	("update UserReg52 set  phno=?,addr=?,mid=? where uname=? and pword=?");
	ps.setLong(1, ub.getPhNo());
	ps.setString(2, ub.getAddr());
	ps.setString(3, ub.getmId());
	ps.setString(4,ub.getuName());
	ps.setString(5, ub.getpWord());
	k=ps.executeUpdate();
	}catch(Exception e) {e.printStackTrace();}
	return k;
	}

}
