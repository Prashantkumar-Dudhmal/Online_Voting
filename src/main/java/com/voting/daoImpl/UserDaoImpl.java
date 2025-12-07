package com.voting.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.voting.dao.UserDao;
import com.voting.entities.User;
import com.voting.utils.DButils;

public class UserDaoImpl implements UserDao {
	private Connection cn;
	private PreparedStatement ps1;
	private PreparedStatement ps2;
	
	public UserDaoImpl(String url,String user,String pass) throws SQLException{
		cn = DButils.getConnection(url, user, pass);
		ps1 = cn.prepareStatement("select * from users where email = ? and password=?");
		ps2 = cn.prepareStatement("update users set status = 1 where id=? ");
	}
	
	@Override
	public void CleanUp() throws SQLException {
		if(cn!=null) {
			cn.close();
			cn=null;
		}
		if(ps1!=null) {
			ps1.close();
			ps1=null;
		}
	}

	@Override
	public User getUser(String email, String password) throws SQLException {
		System.out.println("GetUser Called");
		ps1.setString(1, email);
		ps1.setString(2, password);
		try(ResultSet rs = ps1.executeQuery()){
			System.out.println();
			if(rs.next()) {
//				System.out.println("result came :" + rs.getString(2));
				return new User(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDate(6),rs.getInt(7),rs.getString(8));
			}
		}
		System.out.println("result not came");
		return null;
	}

	@Override
	public int voteCasted(int id) throws SQLException {
		ps2.setInt(1, id);
		return ps2.executeUpdate();
	}

}
