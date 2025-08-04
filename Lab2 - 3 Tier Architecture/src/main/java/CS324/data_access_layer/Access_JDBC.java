package CS324.data_access_layer;

import java.sql.*;
import java.io.File;

public class Access_JDBC {
    private String username;
    private String password;
    private String connectionString;
    private String url;
    private Connection con;

    public void connect() {
    	try {
            // Using UCanAccess driver instead of the deprecated JDBC-ODBC bridge
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            String connectionstr;
            String username;
            String password;

            url = "./data/test.mdb"; //set the path of your access data base

            // Print the absolute path to help locate the database file
            File dbFile = new File(url);
            System.out.println("Looking for database at: " + dbFile.getAbsolutePath());

            if (!dbFile.exists()) {
                System.err.println("ERROR: Database file not found at: " + dbFile.getAbsolutePath());
                System.err.println("Please ensure the database file exists at this location");
            }

            // UCanAccess connection string format
            connectionstr = "jdbc:ucanaccess://" + url.trim();

            connectionString = connectionstr;
            username = "";
            password = "";

            // now we can get the connection from the DriverManager
            con = DriverManager.getConnection(connectionString, username, password);
            System.out.println("Database connection successful");
        }
        catch (ClassNotFoundException e) {
            System.err.println("Error: UCanAccess driver not found. Make sure the JAR file is in your classpath");
            System.err.println("Error details: " + e);
        }
        catch (SQLException e) {
            System.err.println("Error: Database connection failed");
            System.err.println("Error details: " + e);
        }
        catch (Exception e) {
            System.err.println("Error: " + e);
        }
    }

    public void disconnect(){
    	try{
			//	closes the connection (optional)
			con.close();
    	}
        catch (Exception e) {
            System.err.println("Error: " + e);
        }
    }

    public Connection getConnect(){
    	return this.con;
    }

	public String getConnectionString() {
		return connectionString;
	}

	public void setConnectionString(String connectionString) {
		this.connectionString = connectionString;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

    public void saveChanges() {
        try {
            // For Microsoft Access, changes are automatically committed
            // This method is provided for clarity and future compatibility
            if (con != null && !con.isClosed() && !con.getAutoCommit()) {
                con.commit();
            }
        } catch (SQLException e) {
            System.err.println("Error saving changes to database: " + e);
            try {
                if (con != null && !con.isClosed()) {
                    con.rollback();
                }
            } catch (SQLException rollbackEx) {
                System.err.println("Error rolling back transaction: " + rollbackEx);
            }
        }
    }
}
