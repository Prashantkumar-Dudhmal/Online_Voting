package com.voting.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.voting.dao.CandidateDao;
import com.voting.entities.Candidate;
import com.voting.utils.DButils;

public class CandidateDaoImpl implements CandidateDao{
	private Connection cn;
	private PreparedStatement getCandidates;
	private PreparedStatement votesAnalysis;
	private PreparedStatement addVote;
	
	public CandidateDaoImpl(String url,String user,String pass)throws SQLException {
		cn = DButils.getConnection(url,user,pass);
		getCandidates = cn.prepareStatement("select * from candidates order by votes desc");
		votesAnalysis = cn.prepareStatement("select party,sum(votes) as total_votes  from candidates group by party");
		addVote = cn.prepareStatement("update candidates set votes = votes+1 where id=? ");
 	}
	
	@Override
	public void CleanUp() throws SQLException {
		if(cn!=null) {
			cn.close();
			cn=null;
		}
		if(getCandidates!=null) {
			getCandidates.close();
			getCandidates=null;
		}
	}

	@Override
	public List<Candidate> getAllCandidates() throws SQLException {
		System.out.println("GetAllCandidates Called");
		List<Candidate> ls = new ArrayList<>();
		try(ResultSet rs = getCandidates.executeQuery()){
			System.out.println();
			while(rs.next()) {
//				System.out.println("result came :" + rs.getString(2));
				ls.add(new Candidate(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4)));
			}
		}
		return ls;
	}

	@Override
	public int addVote(int id) throws SQLException {
		addVote.setInt(1, id);
		return addVote.executeUpdate();
	}

	@Override
	public List<Candidate> VotesAnalysis() throws SQLException {
		List<Candidate> ls = new ArrayList<>();
		try(ResultSet rs = votesAnalysis.executeQuery()){
			System.out.println();
			while(rs.next()) {
//				System.out.println("result came :" + rs.getString(2));
				ls.add(new Candidate(0,null,rs.getString(1),rs.getInt(2)));
			}
		}
		return ls;
		
 	}

//	@Override
//	public List<Candidate> getTopTwo() throws SQLException {
//		
//		List<Candidate> ls=new ArrayList<>();
//		try(ResultSet rs=getTopTwo.executeQuery()){
//			while(rs.next()) {
//				ls.add(new Candidate(rs.getInt(1),rs.getString(2),rs.getString(3), rs.getInt(4)));
//				
//				
//				
//			}
//		}
//		return null;
//	}

}
