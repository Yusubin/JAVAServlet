package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DBConennect.DataBase;
import VO.userVO;
public class userDAO {
	private DataBase database=null;
	
	public userDAO() {
		database= new DataBase();
	}
	
	public List<userVO> userList(){
		List<userVO> list = new ArrayList<userVO>();
		Connection con = null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		
		try {

			con=database.getConnection();
			String query="select user_id, user_password, user_email, user_address, user_rank, user_phonenumber, user_active, user_date, user_modify_date from user_info";
			pstmt=con.prepareStatement(query);
			rs=pstmt.executeQuery();
			
			
			while(rs.next()) {
				userVO userVo = new userVO();
				
				userVo.setUser_active(rs.getString("user_active"));
				userVo.setUser_address(rs.getString("user_address"));
				userVo.setUser_date(rs.getTimestamp("user_date"));
				userVo.setUser_email(rs.getString("user_email"));
				userVo.setUser_id(rs.getString("user_id"));
				userVo.setUser_modify_date(rs.getTimestamp("user_modify_date"));
				userVo.setUser_password(rs.getString("user_password"));
				userVo.setUser_phonernumber(rs.getString("user_phonenumber"));
				userVo.setUser_rank(rs.getString("user_rank"));
//				userVo.setUser_modifyDate(rs.getTimestamp("user_modifyDate"));
				
				
				list.add(userVo);
			}

			
		}catch(Exception e) {
			e.printStackTrace();

		}finally {
			if( pstmt !=null) {
				try {
					 rs.close();
					 pstmt.close();
					 con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}	
		}
		return list;


	}
}
