package dao;

import bean.Teacher;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeacherDao extends Dao {

	public Teacher get(String id) throws Exception {

		Connection con=getConnection();

		PreparedStatement st=con.prepareStatement(
			"select *	 from Teacher where id = ?");
		st.setString(1,id);
		ResultSet rs=st.executeQuery();

		Teacher t=null;
		if(rs.next()){
			SchoolDao s=new SchoolDao();
			t=new Teacher();
			t.setId(rs.getString("id"));
			t.setPassword(rs.getString("password"));
			t.setName(rs.getString("name"));
			t.setSchool(s.get(rs.getString("school_cd")));
			st.close();
			con.close();
			return t;
		}else{
			st.close();
			con.close();
			return t;
		}

	}

	public Teacher login(String id,String password) throws Exception{
		Teacher r = get(id);
		if(password.equals(r.getPassword())){
			return get(id);
		}else{
			return null;
		}
	}
}