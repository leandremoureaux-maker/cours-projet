package model.dao.StudentDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import model.dao.DAO;
import model.entity.Student;

public class StudentDAO extends DAO<Student, String> {
    
    @Override
    public int create(Student stud) {
        try (Connection con = getConnection();
            PreparedStatement st = con.prepareStatement("INSERT INTO STUDENT(id, name, firstName) VALUES (?, ?)")) {
            st.setString(1, stud.getName());
            st.setString(2, stud.getFirstName());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
        
    }

    @Override
    public List<Student> findAll() {
        List<Student> users = new LinkedList<>();
        try (Connection con = getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM STUDENT")) {
            while (rs.next()) {
                String nom = rs.getString("name");
                String pwd = rs.getString("firstName");
                users.add(new Student(nom, pwd));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return users;
    }

    @Override
    public Student findByID(String id) {
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT WHERE ID= ?")) {
            st.setString(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    String l = rs.getString("name");
                    String p = rs.getString("firstName");
                    return new Student(l, p);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    
    public Student findByLoginPwd(String name, String firstName) {
        Student user = null;
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT WHERE name= ? AND firstName = ?")) {
            st.setString(1,name);
            st.setString(2, firstName);
            try (ResultSet rs = st.executeQuery()){
                if(rs.next()) {
                    String l = rs.getString("name");
                    String p = rs.getString("firstName");
                    return new Student(l,p);
                }
            }catch (SQLException e){
                e.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public int update(Student stud) {
        String query = "UPDATE STUDENT SET name= ? WHERE firstName= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, stud.getName());
            st.setString(2, stud.getFirstName());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
    }

    @Override
    public int delete(Student stud) {
        String query = "DELETE FROM STUDENT WHERE name= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, stud.getName());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
    }

    public Connection isConnected() throws SQLException {
        return getConnection();
    }

    
}
