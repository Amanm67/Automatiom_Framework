package cbfx.web.Utils;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.testng.annotations.Test;

public class DbConnections {
	
	static Connection con;
	static Statement stmt;
	static ResultSet rs=null;
	static Properties prop;
	static FileInputStream file;
	final static String filepath=".\\PropertiesConfig";



	
	@Test
	public static void DbConnection1(String query) throws SQLException, ClassNotFoundException {
		try {
			System.out.println("load the Mysql driver using class.forName");
			Class.forName("com.mysql.cj.jdbc.Driver");
			prop= new Properties();
			file = new FileInputStream(filepath);
			prop.load(file);

		}catch(Exception e) {
			System.out.println(e.toString());
		}
		Map<String,String> map= new HashMap<String,String>();
		//Map<String,String> tests= new HashMap<String,String>();

        String ip=prop.getProperty("ip");
		String username = prop.getProperty("username");
		String pass = prop.getProperty("password");
		con = DriverManager.getConnection("jdbc:mysql:"+ip, username, pass);
		System.out.println("Connection Stablesed");
		stmt = con.createStatement();
		rs = stmt.executeQuery(query);
		
		if(rs.next()) {
		
			map.put("name", rs.getString("name"));
			map.put("email", rs.getString("email"));
			
		}
		if(rs.next()) {
			
			for(Map.Entry<String, String> entry: map.entrySet()) {
				String value =rs.getString(entry.getKey());
				map.put(entry.getKey(), value);
				
			}
		}
		
		

	System.out.println(map);

			
		}


	
	
	@Test
	public static Map<String,String> DbConnection1(String query, Map<String,String> coln) throws SQLException, ClassNotFoundException {
		try {
			System.out.println("load the Mysql driver using class.forName");
			Class.forName("com.mysql.cj.jdbc.Driver");
			prop= new Properties();
			file = new FileInputStream(filepath);
			prop.load(file);

		}catch(Exception e) {
			System.out.println(e.toString());
		}
		Map<String,String> map= new HashMap<String,String>();
		//Map<String,String> tests= new HashMap<String,String>();

        String ip=prop.getProperty("ip");
		String username = prop.getProperty("username");
		String pass = prop.getProperty("password");
		con = DriverManager.getConnection("jdbc:mysql:"+ip, username, pass);
		System.out.println("Connection Stablesed");
		stmt = con.createStatement();
		rs = stmt.executeQuery(query);
		
		if(rs.next()) {
			
			for(Map.Entry<String, String> entry: coln.entrySet()) {
				String value =rs.getString(entry.getKey());
				coln.put(entry.getKey(), value);
				
			}
		}
		
		
        return coln;

			
		}

public Map<String,String> verifyDB(String name) throws ClassNotFoundException, SQLException{
	Map<String,String> data_db= new HashMap<String,String>();
	data_db.put("name", null);
	data_db.put("email", null);
	String query= "select * from employee where name ='"+name+"'";
	data_db= DbConnections.DbConnection1(query, data_db);
	return data_db;
	
	
}
@Test
public void befordb() throws ClassNotFoundException, SQLException {
	String name="Amit Sharma";
	String email="";
	Map<String,String> data = verifyDB(name);
		email =data.get("email");
		System.out.println(email);
	
	
}
	
}

