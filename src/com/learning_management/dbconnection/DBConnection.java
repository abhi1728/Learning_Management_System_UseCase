package com.learning_management.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	// open a connection
	// close a connection

	// get the connection

	//establishes a connection to the db
	public static Connection getConnection()

	{

		String connectionURL = "jdbc:mysql://localhost:3306/learning_management?useSSL=false";

		String userName = "root";

		String password = "experion@123";

		Connection connection = null;

		try {

			connection = DriverManager.getConnection(connectionURL, userName, password);

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return connection;

	}

	// close the connection

	public static void closeConnection(Connection connection)

	{

		try {

			connection.close();

		} catch (SQLException e) {

			e.printStackTrace();

		}

	}

}
