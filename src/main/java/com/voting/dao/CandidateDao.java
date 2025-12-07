package com.voting.dao;

import java.sql.SQLException;
import java.util.List;

import com.voting.entities.Candidate;

public interface CandidateDao extends BaseDao {
	public List<Candidate> getAllCandidates() throws SQLException;
	public int addVote(int id) throws SQLException;
	public List<Candidate> VotesAnalysis() throws SQLException;
	
	
}
