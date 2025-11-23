package rentalconsole;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsoleStockDB {

    public static int getStock(String kategori, String jenis) {
        try {
            Connection con = ConnectorDB.configDB();
            String sql = "SELECT stok FROM rental_konsol WHERE kategori=? AND jenis_konsol=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, kategori);
            ps.setString(2, jenis);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("stok");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static boolean kurangiStok(String kategori, String jenis) {
        try {
            Connection con = ConnectorDB.configDB();
            String sql = "UPDATE rental_konsol SET stok = stok - 1 WHERE kategori=? AND jenis_konsol=? AND stok > 0";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, kategori);
            ps.setString(2, jenis);

            int updated = ps.executeUpdate();
            return updated == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
}