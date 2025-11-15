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
@WebServlet("/edit")
@SuppressWarnings("serial")

public class EditProfileServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req,HttpServletResponse res)
			throws ServletException,IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			Cookie c[]=req.getCookies();
			if(c==null) {
			pw.println("Invalid User");
			RequestDispatcher rd=
			req.getRequestDispatcher("input.html");
			rd.include(req, res);
			}else {
			ServletContext sct=this.getServletContext();
			UserBean ub=(UserBean)sct.getAttribute("ub");
			pw.println("<form action='update' method='post'>");
			pw.println("PhoneNo:<input type='text' name='phno' value='"+ub.getPhNo()+"'><br>");
			pw.println("Address:<input type='text' name='addr' value='"+ub.getAddr()+"'><br>");
			pw.println("MailId:<input type='text' name='mid' value='"+ub.getmId()+"'><br>");
			pw.println("<input type='submit' value='Update'>");
			pw.println("</form>");
			}
			}

}
