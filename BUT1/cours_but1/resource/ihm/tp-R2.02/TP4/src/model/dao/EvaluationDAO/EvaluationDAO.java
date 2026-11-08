package model.dao.EvaluationDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import model.dao.DAO;
import model.entity.Evaluation;

public class EvaluationDAO extends DAO<Evaluation,String> {

    @Override
    public int create(Evaluation eva) {
        try (Connection con = getConnection();
            PreparedStatement st = con.prepareStatement("INSERT INTO STUDENT(id, name, firstName) VALUES (?, ?)")) {
            st.setFloat(1, eva.getScore());
            st.setInt(2, eva.getCoefficient());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
        
    }


    @Override
    public List<Evaluation> findAll() {
        List<Evaluation> eval = new LinkedList<>();
        try (Connection con = getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM STUDENT")) {
            while (rs.next()) {
                float score = rs.getFloat("score");
                int coeff = rs.getInt("coeff");
                eval.add(new Evaluation(score, coeff));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return eval;
    }


    @Override
    public Evaluation findByID(String id) {
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT WHERE ID= ?")) {
            st.setString(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    float score = rs.getFloat("score");
                    int coeff = rs.getInt("coeff");
                    return new Evaluation(score, coeff);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    
    public Evaluation findByLoginPwd(float score, int coeff) {
        Evaluation eval = null;
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT WHERE name= ? AND firstName = ?")) {
            st.setFloat(1,score);
            st.setInt(2,coeff);
            try (ResultSet rs = st.executeQuery()){
                if(rs.next()) {
                    String l = rs.getString("name");
                    String p = rs.getString("firstName");
                    return new Evaluation(score, coeff);
                }
            }catch (SQLException e){
                e.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return eval;
    }


    @Override
    public int update(Evaluation eval) {
        String query = "UPDATE STUDENT SET name= ? WHERE firstName= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setFloat(1, eval.getScore());
            st.setInt(2, eval.getCoefficient());
            return st.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return -1;
        }
    }


    @Override
    public int delete(Evaluation eval) {
        String query = "DELETE FROM STUDENT WHERE name= ?";
        try (Connection con = getConnection();
                PreparedStatement st = con.prepareStatement(query)) {
            st.setFloat(1, eval.getScore());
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
