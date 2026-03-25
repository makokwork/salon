package dao;

import domain.Service;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    public List<Service> findAll() {
        List<Service> list = new ArrayList<>();

        try {
            Connection conn = DbConnectionBuilder.getConnection();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM services");

            while (rs.next()) {
                Service s = new Service(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("price"),
                        rs.getInt("duration")
                );
                list.add(s);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(Service s) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "INSERT INTO services (name, price, duration) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setDouble(2, s.getPrice());
            ps.setInt(3, s.getDuration());

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public void delete(Long id) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "DELETE FROM services WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setLong(1, id);
            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void update(Service s) {
        try {
            Connection conn = DbConnectionBuilder.getConnection();

            String sql = "UPDATE services SET name=?, price=?, duration=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setDouble(2, s.getPrice());
            ps.setInt(3, s.getDuration());
            ps.setLong(4, s.getId());

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}