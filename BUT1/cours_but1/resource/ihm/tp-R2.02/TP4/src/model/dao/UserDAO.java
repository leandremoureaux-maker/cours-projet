package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import model.entity.User;

public class UserDAO extends DAO<User, String> {

    @Override
    public int create(User user) {
        try (Connection con = getConnection();
            PreparedStatement st = con.prepareStatement("INSERT INTO USER(email , motDePasse) VALUES (?, ?)")) {
            st.setString(1, user.getLogin());
            st.setString(2, user.getPwd());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
        
    }

    @Override
    public List<User> findAll() {
        List<User> users = new LinkedList<>();
        try (Connection con = getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM USER")) {
            while (rs.next()) {
                String nom = rs.getString("email");
                String pwd = rs.getString("motDePasse");
                users.add(new User(nom, pwd));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return users;
    }

    @Override
    public User findByID(String login) {
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM USER WHERE email= ?")) {
            st.setString(1, login);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    String l = rs.getString("email");
                    String p = rs.getString("motDePasse");
                    return new User(l, p);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    
    public User findByLoginPwd(String login, String pwd) {
        User user = null;
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM USER WHERE email= ? AND motDePass = ?")) {
            st.setString(1,login);
            st.setString(2, pwd);
            try (ResultSet rs = st.executeQuery()){
                if(rs.next()) {
                    String l = rs.getString("email");
                    String p = rs.getString("motDePasse");
                    return new User(l,p);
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
    public int update(User user) {
        String query = "UPDATE USER SET motDePasse= ? WHERE email= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, user.getPwd());
            st.setString(2, user.getLogin());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
    }

    @Override
    public int delete(User user) {
        String query = "DELETE FROM USER WHERE email= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, user.getLogin());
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