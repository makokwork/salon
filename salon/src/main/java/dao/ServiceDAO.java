package dao;

import domain.Service;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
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
}