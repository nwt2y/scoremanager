package dao;

import bean.School;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SchoolDao extends Dao {

    public School get(String cd) throws Exception {

        Connection con = getConnection();

        PreparedStatement st = con.prepareStatement(
            "SELECT * FROM school WHERE cd = ?");
        st.setString(1, cd);
        ResultSet rs = st.executeQuery();

        School s = null;

        if (rs.next()) {
            s = new School();
            s.setCd(rs.getString("cd"));
            s.setName(rs.getString("name"));
        }

        rs.close();
        st.close();
        con.close();

        return s;
    }
}