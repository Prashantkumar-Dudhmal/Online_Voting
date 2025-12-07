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
import java.util.List;

import com.voting.dao.CandidateDao;
import com.voting.dao.UserDao;
import com.voting.daoImpl.CandidateDaoImpl;
import com.voting.daoImpl.UserDaoImpl;
import com.voting.entities.Candidate;
import com.voting.entities.User;


@WebServlet("/VoterServlet")
public class VoterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CandidateDao cdao;
	private UserDao udao;
	
	public void init() throws ServletException {
		System.out.println("VoterServlet Init");
		ServletContext ctx = getServletContext();
		String url = ctx.getInitParameter("DBURL");
		String user = ctx.getInitParameter("DBuser");
		String pass = ctx.getInitParameter("DBPass");
		try {
			udao = new UserDaoImpl(url, user, pass);
			cdao = new CandidateDaoImpl(url, user, pass);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Error in VoterServlet",e);
		}
		
		System.out.println("VoterServlet Init out");
	}

	public void destroy() {
		try {
			udao.CleanUp();
			cdao.CleanUp();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession ss = request.getSession();
		User currUser = (User)ss.getAttribute("user_details");
		try {
		if(currUser.getStatus()==0) {
			//user not voted
			//forward to Vote JSP
				List<Candidate> ls = cdao.getAllCandidates();
				
				request.setAttribute("candidate_list", ls);
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/vote.jsp");
				rd.forward(request, response);
		}
		else {
			//user has already voted
			//redirect to logout with a message that you have already voted
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/logout.jsp?msg=You have Already Voted!!");
			rd.forward(request, response);
		}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//called after casting the vote
		// modify votes in the database
		try {
			HttpSession ss = request.getSession();
			User currUser = (User)ss.getAttribute("user_details");
			int userId = currUser.getUserId();
			int cId = Integer.parseInt(request.getParameter("votedTo"));
			
			int res = cdao.addVote(cId);
			int res2 = udao.voteCasted(userId);
			if(res==1 && res2==1) {
				RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/logout.jsp");
				rd.forward(request, response);
			}else {
				if(res!=1) {
					System.out.println("AddVote Query Failed!");					
				}
				if(res2!=1) {
					System.out.println("User status update Query Failed!");					
				}
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/logout.jsp?msg=addVote Failed plz vote again");
			rd.forward(request, response);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
