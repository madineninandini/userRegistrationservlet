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
@WebServlet("/log")

public class LoginServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)
			throws ServletException,IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			UserBean ub=new loginDAO().login(req);
			if(ub==null) {
			pw.println("Invalid Login Process....<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("input.html");
			rd.include(req, res);
			}else {
			ServletContext sct=this.getServletContext();
			sct.setAttribute("ub",ub);
			Cookie ck=new Cookie("fname",ub.getfName());
			res.addCookie(ck);
			pw.println("Welcome user:"+ub.getfName()+"<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("link.html");
			rd.include(req, res);
			}
			}

}
