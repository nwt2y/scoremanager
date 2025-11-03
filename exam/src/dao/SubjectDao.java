package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;

public class SubjectDao extends Dao{

public Subject get(String cd, School school) throws Exception{

  Connection con=getConnection();

  PreparedStatement st=con.prepareStatement(
    "select * from Subject where school_cd = ? and cd = ?  ");
  st.setString(1, school.getCd());
  st.setString(2, cd);
  ResultSet rs=st.executeQuery();

  Subject subject=null;
  if(rs.next()){
   SchoolDao dao=new SchoolDao();
   subject=new Subject();
   subject.setSchool(dao.get(rs.getString("school_cd")));
   subject.setCd(rs.getString("cd"));
   subject.setName(rs.getString("name"));
   st.close();
   con.close();
   return subject;
  }else{
   st.close();
   con.close();
   return subject;
  }
}

public List<Subject> filter(School school) throws Exception {

     Connection con = getConnection();

     PreparedStatement st = con.prepareStatement(
         "SELECT * FROM subject WHERE school_cd = ?"
     );
     st.setString(1, school.getCd());

     ResultSet rs = st.executeQuery();

     List<Subject> list = new ArrayList<Subject>();
     while (rs.next()) {
         Subject subject = new Subject();
         subject.setCd(rs.getString("cd"));
         subject.setName(rs.getString("name"));
         subject.setSchool(school);

         list.add(subject);
     }

     rs.close();
     st.close();
     con.close();

     return list;
}

//
public boolean save(Subject subject) throws Exception {
	    Connection connection = getConnection();
	    PreparedStatement statement = null;
	    int count = 0;

	    try {
	        // すでに存在するか確認
	        School school = subject.getSchool(); // まず、School オブジェクトを取得
	        Subject old = get(subject.getCd(), school); // get メソッドに School を渡す
	        if (old == null) {
	            // INSERT
	            statement = connection.prepareStatement(
	                "INSERT INTO subject (cd, name, school_cd) VALUES (?, ?, ?)"
	            );
	            statement.setString(1, subject.getCd());
	            statement.setString(2, subject.getName());
	            statement.setString(3, subject.getSchool().getCd());
	        } else {
	            // UPDATE
	            statement = connection.prepareStatement(
	                "UPDATE subject SET name = ?, school_cd = ? WHERE cd = ?"
	            );
	            statement.setString(1, subject.getName());
	            statement.setString(2, subject.getSchool().getCd());
	            statement.setString(3, subject.getCd());
	        }

	        count = statement.executeUpdate();

	    } catch (Exception e) {
	        throw e;
	    } finally {
	        if (statement != null) {
	            try {
	                statement.close();
	            } catch (SQLException sqle) {
	                throw sqle;
	            }
	        }
	        if (connection != null) {
	            try {
	                connection.close();
	            } catch (SQLException sqle) {
	                throw sqle;
	            }
	        }
	    }

	    return count > 0;
	}


public boolean delete(Subject subject) throws Exception {
    Connection con = null;
    PreparedStatement statement = null;
    int count = 0;
    try {
        con = getConnection();

        statement = con.prepareStatement(
            "DELETE FROM SUBJECT WHERE CD = ?"
        );
        statement.setString(1, subject.getCd());

        count = statement.executeUpdate();

    } catch (Exception e) {
    	e.printStackTrace();
        throw e;
    } finally {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException sqle) {
                throw sqle;
            }
        }
        if (con != null) {
            try {
                con.close();
            } catch (SQLException sqle) {
                throw sqle;
            }
        }
    }

    return count > 0;
    }
}

