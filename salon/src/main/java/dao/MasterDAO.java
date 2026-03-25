package dao;

import domain.Master;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class MasterDAO {

    public List<Master> findAll() {
        List<Master> list = new ArrayList<>();

        try {
            Connection conn = DbConnectionBuilder.getConnection();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM masters");

            while (rs.next()) {
                Master m = new Master(
                        rs.getLong("id"),
                        rs.getString("fullname"),
                        rs.getString("position"),
                        rs.getString("phone")
                );
                list.add(m);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(Master m) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "INSERT INTO masters (fullname, position, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, m.getFullName());
            ps.setString(2, m.getPosition());
            ps.setString(3, m.getPhone());

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void delete(Long id) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "DELETE FROM masters WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setLong(1, id);
            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void update(Master m) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "UPDATE masters SET fullname=?, position=?, phone=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, m.getFullName());
            ps.setString(2, m.getPosition());
            ps.setString(3, m.getPhone());
            ps.setLong(4, m.getId());

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}