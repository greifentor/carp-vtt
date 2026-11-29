import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class ShowFields {

    // MariaDB-Verbindung
    private static final String JDBC_URL =
            "jdbc:mariadb://localhost:3306/carpvtttest";

    private static final String USER =
            "carpvtttest";

    private static final String PASSWORD =
            "password";

    public static void main(String[] args) {
        try {
            Class.forName("org.mariadb.jdbc.Driver");

            try (Connection connection =
                         DriverManager.getConnection(JDBC_URL, USER, PASSWORD)) {

                DatabaseMetaData metaData = connection.getMetaData();

                System.out.println("Datenbankprodukt : " + metaData.getDatabaseProductName());
                System.out.println("Version          : " + metaData.getDatabaseProductVersion());
                System.out.println();

                printColumnMetadata(metaData);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printColumnMetadata(DatabaseMetaData metaData) throws Exception {

        try (ResultSet rs = metaData.getColumns(null, null, "%", "%")) {

            String format =
                    "%-20s %-30s %-30s %-20s %-10s %-10s %-10s %-10s %-10s %-15s %-15s %-30s%n";

            System.out.printf(
                    format,
                    "SCHEMA",
                    "TABELLE",
                    "SPALTE",
                    "DB_TYP",
                    "SQL_TYP",
                    "LÄNGE",
                    "DEZ",
                    "NULL",
                    "POSITION",
                    "AUTOINCREMENT",
                    "GENERIERT",
                    "DEFAULT");

            System.out.println("-".repeat(260));

            while (rs.next()) {

                System.out.printf(
                        format,
                        value(rs.getString("TABLE_SCHEM")),
                        value(rs.getString("TABLE_NAME")),
                        value(rs.getString("COLUMN_NAME")),
                        value(rs.getString("TYPE_NAME")),
                        rs.getInt("DATA_TYPE"),
                        rs.getInt("COLUMN_SIZE"),
                        rs.getInt("DECIMAL_DIGITS"),
                        value(rs.getString("IS_NULLABLE")),
                        rs.getInt("ORDINAL_POSITION"),
                        getStringSafe(rs, "IS_AUTOINCREMENT"),
                        getStringSafe(rs, "IS_GENERATEDCOLUMN"),
                        value(rs.getString("COLUMN_DEF")));
            }
        }
    }

    private static String getStringSafe(ResultSet rs, String column) {
        try {
            return value(rs.getString(column));
        } catch (Exception e) {
            return "";
        }
    }

    private static String value(Object value) {
        return value == null ? "" : value.toString();
    }
}