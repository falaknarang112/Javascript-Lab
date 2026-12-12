import java.sql.*;
public class Lab16_Transactions {
    static void transfer(Connection con,int receiver) throws SQLException {
        con.setAutoCommit(false);
        try(PreparedStatement debit=con.prepareStatement(
                    "UPDATE Accounts SET balance=balance-200 WHERE id=1 AND balance>=200");
            PreparedStatement credit=con.prepareStatement(
                    "UPDATE Accounts SET balance=balance+200 WHERE id=?")) {
            int a=debit.executeUpdate();
            credit.setInt(1,receiver);
            int b=credit.executeUpdate();
            if(a!=1 || b!=1) throw new SQLException("Transfer failed");
            con.commit(); System.out.println("Committed");
        } catch(SQLException e) {
            con.rollback();
            System.out.println("Rolled back: "+e.getMessage()+" "+e.getSQLState()+" "+e.getErrorCode());
        } finally { con.setAutoCommit(true); }
    }
    public static void main(String[] args) throws SQLException {
        try(Connection con=Lab10_DatabaseConnection.connect(); Statement st=con.createStatement()) {
            st.executeUpdate("CREATE TEMPORARY TABLE Accounts(id INT PRIMARY KEY,balance INT) ENGINE=InnoDB");
            st.executeUpdate("INSERT INTO Accounts VALUES(1,900),(2,400)");
            transfer(con,2); transfer(con,99);
            try(ResultSet rs=st.executeQuery("SELECT * FROM Accounts")) {
                while(rs.next()) System.out.println(rs.getInt(1)+": "+rs.getInt(2));
            }
        }
    }
}
