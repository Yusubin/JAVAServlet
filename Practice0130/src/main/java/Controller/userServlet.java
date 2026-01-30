package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import DAO.userDAO;
import VO.userVO;

/**
 * Servlet implementation class userServlet
 */
@WebServlet("/userServlet")
public class userServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		
		response.setContentType("text/html; charset=utf-8");
//		PrintWriter out=response.getWriter();
	
		userDAO m_dao = new userDAO();
		List<userVO>list =m_dao.userList();
		request.setAttribute("userList", list);
		System.out.println(
			    getServletContext().getRealPath("/WEB-INF/views/result.jsp")
			);
		request.getRequestDispatcher("/WEB-INF/views/result.jsp")
	       .forward(request, response);

		
//		
//		
//
//		String data="<html>";
//		data+="<style>";
//		data+="table{width:100%; border-top:1px solid #444444; border-collapse:collapse;}";
//		data+="th,td{border-bottom:1px solid #444444; padding:10px}";
//		data+="</style>";
//		data+="<body>";
//		data+="<table>";
//		data+="<tr>";
//		data+="<td>User_id</td>";
//		data+="<td>getUser_address</td>";
//		data+="<td>getUser_email</td>";
//		data+="<td>User_active</td>";
//		data+="<td>User_phonernumber</td>";
//		data+="<td>User_password</td>";
//		data+="<td>User_rank</td>";
//		data+="<td>getUser_date()</td>";
//		data+="<td>User_modify_date</td>";
//		data+="</tr>";
//		for(int i=0; i<list.size(); i++) {
//			userVO userVo=(userVO)list.get(i);
//			data+="<tr>";
//			data+="<td>"+userVo.getUser_id()+"</td>";
//			data+="<td>"+userVo.getUser_address()+"</td>";
//			data+="<td>"+userVo.getUser_email()+"</td>";
//			data+="<td>"+userVo.getUser_active()+"</td>";
//			data+="<td>"+userVo.getUser_phonernumber()+"</td>";
//			data+="<td>"+userVo.getUser_password()+"</td>";
//			data+="<td>"+userVo.getUser_rank()+"</td>";
//			data+="<td>"+userVo.getUser_date()+"</td>";
//			data+="<td>"+userVo.getUser_modify_date()+"</td>";
//			data+="</tr>";
//		}
//		data+="</table>";
//		data+="</body>";
//		data+="</html>";
//		
//		
//		out.print(data);
	}

}
