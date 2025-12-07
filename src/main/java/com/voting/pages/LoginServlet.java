package com.voting.pages;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

import com.voting.dao.UserDao;
import com.voting.daoImpl.UserDaoImpl;
import com.voting.entities.User;




@WebServlet(value="/login",loadOnStartup = 1)
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao udao;
	
	public void init() throws ServletException {
		System.out.println("LoginServlet Init");
		ServletContext ctx = getServletContext();
		String url = ctx.getInitParameter("DBURL");
		String user = ctx.getInitParameter("DBuser");
		String pass = ctx.getInitParameter("DBPass");
//		System.out.println("url: "+url);
//		System.out.println("usr: "+user);
//		System.out.println("pass: "+pass);
		
		try {
			udao = new UserDaoImpl(url, user, pass);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Error in LoginServlet",e);
		}
		
		System.out.println("LoginServlet Init out");
	}

	
	public void destroy() {
		try {
			udao.CleanUp();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("em");
		String pass = request.getParameter("pwd");
		User currentUser;
		try {
			currentUser = udao.getUser(email, pass);
			if(currentUser!=null) {
				HttpSession session = request.getSession();
				session.setAttribute("user_details", currentUser);
				if(currentUser.getRole().equals("voter")) {
					System.out.println("Voter Login Success!!");
					String url = response.encodeURL("VoterServlet");
					RequestDispatcher rd1 = request.getRequestDispatcher(url);
					rd1.forward(request, response);
				}
				else if(currentUser.getRole().equals("admin")) {
					System.out.println("Admin Login Success!!");
					String url = response.encodeURL("AdminServlet");
					RequestDispatcher rd2 = request.getRequestDispatcher(url);
					rd2.forward(request, response);
				}
				else {
					String url = response.encodeURL("/WEB-INF/views/login.jsp?msg=The Role Is Not Recognised");
					RequestDispatcher rd=request.getRequestDispatcher(url);
					rd.forward(request, response);
				}
			}
			else {
				String url = response.encodeURL("/WEB-INF/views/login.jsp?msg=Invalid Email or Password");
				RequestDispatcher rd=request.getRequestDispatcher(url);
				rd.forward(request, response);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
//		System.out.println("DoPost Of Login Servlet Called!!");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
