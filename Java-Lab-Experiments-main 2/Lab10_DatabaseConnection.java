import java.sql.*;
public class Lab10_DatabaseConnection {
    static Connection connect() throws SQLException {
        String host=System.getenv().getOrDefault("LAB_DB_HOST", "localhost:3306");
        String database=System.getenv().getOrDefault("LAB_DB_NAME", "java_lab");
        String username=System.getenv().getOrDefault("LAB_DB_USER", "root");
        String password=System.getenv("LAB_DB_PASSWORD");
        if(password==null || password.isBlank())
            throw new SQLException("Set LAB_DB_PASSWORD before running this experiment");
        String url="jdbc:mysql://"+host+"/"+database+"?serverTimezone=UTC";
        return DriverManager.getConnection(url,username,password);
    }
    public static void main(String[] args) throws SQLException {
        try(Connection con=connect(); Statement st=con.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student(id INT PRIMARY KEY,name VARCHAR(50),course VARCHAR(50),marks DOUBLE)");
            st.executeUpdate("INSERT IGNORE INTO Student VALUES(11,'Arjun','CSE',76)");
            try(ResultSet rs=st.executeQuery("SELECT * FROM Student")) {
                while(rs.next()) System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
            }
        }
    }
}
