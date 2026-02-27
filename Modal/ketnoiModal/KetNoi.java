package ketnoiModal;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoi {
	public Connection cn;
	public void ketNoi() throws Exception{
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		String url="jdbc:sqlserver://DESKTOP-V8ODUMG:1433;databaseName=Luxcine;user=sa; password=123";
		cn=DriverManager.getConnection(url);
    	System.out.println("Da ket noi");
	}
}
