package dao;

import entity.Student;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    public boolean addStudent(Student student){
        String sql = "insert into student(id,name,age,score) values (?,?,?,?)";
        try(
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setString(1,student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3,student.getAge());
            ps.setDouble(4,student.getScore());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean deleteStudent(String id){
        String sql = "delete from student where id = ?";
        try(
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setString(1,id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateStudent(Student student){
        String sql = "update student set score = ?,age = ?,name = ? where id = ?";
        try(
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setDouble(1,student.getScore());
            ps.setInt(2,student.getAge());
            ps.setString(3,student.getName());
            ps.setString(4,student.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public Student findStudentById(String id){
        String sql = "select * from student where id = ?";
        try(
                Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setString(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Student student = new Student();
                student.setId(rs.getString("id"));
                student.setName(rs.getString("name"));
                student.setAge(rs.getInt("age"));
                student.setScore(rs.getDouble("score"));
                return student;
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public List<Student> findAllStudents(){
        List<Student> list = new ArrayList<>();
        String sql = "select id, name, age, score from student";
        try(
                Connection conn = DBUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ){
            while(rs.next()){
                Student student = new Student();
                student.setId(rs.getString("id"));
                student.setName(rs.getString("name"));
                student.setAge(rs.getInt("age"));
                student.setScore(rs.getDouble("score"));
                list.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
