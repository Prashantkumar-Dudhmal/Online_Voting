package com.voting.dao;

import java.sql.SQLException;

import com.voting.entities.User;

public interface UserDao extends BaseDao {
	public User getUser(String email,String password)throws SQLException;
	public int voteCasted(int id)throws SQLException;
}
