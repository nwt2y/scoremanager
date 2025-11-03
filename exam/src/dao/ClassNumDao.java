package dao;

import bean.ClassNum;
import bean.School;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClassNumDao extends Dao {

    public ClassNum get(String class_num, School school) {
        ClassNum classNum = null;
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM class_num WHERE class_num = ? AND school_cd = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, class_num);
            stmt.setString(2, school.getCd());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                classNum = new ClassNum();
                classNum.setclass_num(rs.getString("class_num"));
                classNum.setSchool(school);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classNum;
    }

    public List<String> filter(School school) {
        List<String> classNums = new ArrayList<>();
        try (Connection conn = getConnection()) {
            String sql = "SELECT class_num FROM class_num WHERE school_cd = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, school.getCd());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                classNums.add(rs.getString("class_num"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classNums;
    }

    public boolean save(ClassNum classNum) {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO class_num (class_num, school_cd) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, classNum.getclass_num());
            stmt.setString(2, classNum.getSchool().getCd());
            int result = stmt.executeUpdate();
            return result == 1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean save(ClassNum classNum, String newClassNum) {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE class_num SET class_num = ? WHERE class_num = ? AND school_cd = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newClassNum);
            stmt.setString(2, classNum.getclass_num());
            stmt.setString(3, classNum.getSchool().getCd());
            int result = stmt.executeUpdate();
            return result == 1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}