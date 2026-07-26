import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {

        Jdb jdb = new Jdb();
        jdb.getConnection();

        String s1 = "CREATE TABLE IF NOT EXISTS warehouses (\n"
                + "id INTEGER PRIMARY KEY ,\n"
                + "	name text NOT NULL,\n"
                + "	capacity real\n"
                + ");";

        jdb.executeStatement(s1);
        String s11 = "ALTER TABLE warehouses  MODIFY COLUMN id INT NOT NULL\n";
        String s22 ="ALTER TABLE warehouses \n" +
                "MODIFY COLUMN id INT DEFAULT 0;";

        jdb.executeStatement(s11);
        jdb.executeStatement(s22);
        jdb.insert(1,"Raw Materials", 3000);
        jdb.insert(2,"Semifinished Goods", 4000);
        jdb.insert(3,"Finished Goods", 5000);
        jdb.selectAll();
        jdb.update(3, "Finished Products", 5500);
        jdb.delete(3);
    }
}