package p1;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/view")

public class ViewProfileServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req,HttpServletResponse res)
			throws ServletException,IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			Cookie c[]=req.getCookies();
			if(c==null) {
			pw.println("Invalid User..<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("input.html");
			rd.include(req, res);
			}else {
			ServletContext sct=this.getServletContext();
			UserBean ub=(UserBean)sct.getAttribute("ub");
			pw.print(ub.getfName()+"&nbsp&nbsp&nbsp"
			+ub.getlName()+"&nbsp&nbsp&nbsp"
			+ub.getPhNo()+"&nbsp&nbsp&nbsp"
			+ub.getAddr()+"&nbsp&nbsp&nbsp"
			+ub.getmId()+"&nbsp&nbsp&nbsp"
			+"<a href='edit'>EditProfile</a>"
			+"&nbsp&nbsp&nbsp"
			+"<a href='logout'>Logout</a>"
			);
			}
			}

}
