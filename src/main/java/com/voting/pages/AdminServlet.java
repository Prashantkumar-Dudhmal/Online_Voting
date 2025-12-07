package com.voting.pages;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.voting.dao.CandidateDao;
import com.voting.daoImpl.CandidateDaoImpl;
import com.voting.entities.Candidate;


@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private CandidateDao cdao;
	
	public void init() throws ServletException {
		System.out.println("VoterServlet Init");
		ServletContext ctx = getServletContext();
		String url = ctx.getInitParameter("DBURL");
		String user = ctx.getInitParameter("DBuser");
		String pass = ctx.getInitParameter("DBPass");
		try {
			cdao = new CandidateDaoImpl(url, user, pass);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Error in VoterServlet",e);
		}
		
		System.out.println("VoterServlet Init out");
	}

	public void destroy() {
		try {
			cdao.CleanUp();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {
			List<Candidate>ls= cdao.getAllCandidates();
			List<Candidate> ls2=cdao.VotesAnalysis();
			
			request.setAttribute("can_list", ls);
			request.setAttribute("analysis", ls2);
			String url=response.encodeURL("/WEB-INF/views/admin.jsp");
			RequestDispatcher rd = request.getRequestDispatcher(url);
			rd.forward(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
