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
@WebServlet("/update")
@SuppressWarnings("serial")

public class UpdateProfileServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res)
			throws ServletException,IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			Cookie c[]=req.getCookies();
			if(c==null) {
			pw.println("Invalid User....<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("input.html");
			rd.include(req, res);
			}else {
			ServletContext sct=this.getServletContext();
			UserBean ub=(UserBean)sct.getAttribute("ub");
			ub.setPhNo(Long.parseLong(req.getParameter("phno")));
			ub.setAddr(req.getParameter("addr"));
			ub.setmId(req.getParameter("mid"));
			int k=new UpdateProfileDAO().update(ub);
			if(k>0) {
			pw.println("Profile Updated Successfully..<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("link.html");
			rd.include(req, res);
			}
			}
			}

}
