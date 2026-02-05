import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String host = "host.docker.internal";
        int port = 3333;
        String database = "dev";
        String username = "root";
        String password = "a";

        String url = String.format(
                "jdbc:mysql://%s:%d/%s?useSSL=false&allowPublicKeyRetrieval=true",
                host,
                port,
                database);

        try (Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement()) {

            printFirstRow(statement, "deltas");
            printFirstRow(statement, "southwests");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printFirstRow(Statement statement, String tableName) throws Exception {
        try (ResultSet rs = statement.executeQuery("select * from " + tableName + " limit 1")) {
            ResultSetMetaData meta = rs.getMetaData();
            int cols = meta.getColumnCount();

            if (!rs.next()) {
                System.out.println("No rows in " + tableName);
                return;
            }

            System.out.println("First row from " + tableName + ":");
            for (int i = 1; i <= cols; i++) {
                String colName = meta.getColumnLabel(i);
                Object value = rs.getObject(i);
                System.out.println("  " + colName + " = " + value);
            }
        }
    }
}