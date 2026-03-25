package dao;

import domain.Master;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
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
}