package tech.codehunt.crud;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import tech.codehunt.dto.EmployeeDTO;

public class Crud {

    public Crud() {
        createTable();
    }

    public static void createTable() {

        Connection connection = null;
        Statement statement = null;

        try {

            connection = ConnectionFactory.getConnection();

            String sql = "CREATE TABLE IF NOT EXISTS employee ("
                    + "sn INT AUTO_INCREMENT PRIMARY KEY, "
                    + "USERNAME varchar(30) NOT NULL UNIQUE, "
                    + "PASSWORD varchar(30), "
                    + "FULLNAME varchar(30), "
                    + "ADDRESS varchar(200), "
                    + "SALARY int)";

            statement = connection.createStatement();
            statement.execute(sql);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null)
                    statement.close();
                if (connection != null)
                    connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void insert(EmployeeDTO employeeDTO) {

        Connection connection = null;
        Statement statement = null;

        try {

            String sql = "INSERT INTO employee (username, password, fullname, address, salary) VALUES ('"
                    + employeeDTO.getUsername() + "','"
                    + employeeDTO.getPassword() + "','"
                    + employeeDTO.getFullName() + "','"
                    + employeeDTO.getAddress() + "',"
                    + employeeDTO.getSalary() + ")";

            connection = ConnectionFactory.getConnection();
            statement = connection.createStatement();

            statement.executeUpdate(sql);

            System.out.println("Data Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null)
                    statement.close();
                if (connection != null)
                    connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void read(String Username , String Password) {
    	Connection connection  = null;
    	Statement statement = null;
    	
    	try {
    		
    		String sql = "Select * from employee where username = '"+Username+"' and password = '"+Password+"'";

    		
    		connection = ConnectionFactory.getConnection();
    		statement = connection.createStatement();
    		ResultSet resultSet = statement.executeQuery(sql);
    		
    		boolean n = resultSet.next();
//    		while(n) {   ye tab lagege jab ek ye jada data ho table me read krne ke liye 
//    			int getSr = resultSet.getInt("sn");
//    			String getUsername = resultSet.getString("Username");
//    			String getPassword = resultSet.getString("Password");
//    			String getFullName = resultSet.getString("fullName");
//    			String getAddress = resultSet.getString("Address");
//    			int getSalary = resultSet.getInt("Salary");
//    			
//    			
//    		}
    		
    		if(n) {
    			int getSr = resultSet.getInt("sn");
    			String getUsername = resultSet.getString("Username");
    			String getPassword = resultSet.getString("Password");
    			String getFullName = resultSet.getString("fullName");
    			String getAddress = resultSet.getString("Address");
    			int getSalary = resultSet.getInt("Salary");
    			
    			System.out.println("Sn. : "+getSr);
    			System.out.println("Username : "+getUsername);
    			System.out.println("Password : "+getPassword);
    			System.out.println("getFullName : "+getFullName);
    			System.out.println("Address : "+getAddress);
    			System.out.println("Salary : "+getSalary);
    			
    			
    			
    		}else {
    			System.out.println("User Not Found");
    		}
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}finally {
    		try {
    			if(statement!=null) {
        			statement.close();
        		}
        		if(connection != null) {
        			connection.close();
        		}
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    public void Update(String Username , int Salary) {
    	Connection connection  = null;
    	Statement statement = null;
    	
    	try {
    		String sql = "update employee set salary = '"+Salary+"' where Username = '"+Username+"'";
    		connection = ConnectionFactory.getConnection();
    		statement = connection.createStatement();
    		statement.executeUpdate(sql);
    		System.out.println("Data Updated");
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}finally {
    		try {
    			if(statement != null) {
    				statement.close();
    			}
    			if(connection != null) {
    				connection.close();
    			}
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    public void delete(String Username) {
    	Connection connection  = null;
    	Statement statement = null;
    	
    	try {
    		String sql = "delete from employee where Username = '"+Username+"'";
    		connection = ConnectionFactory.getConnection();
    		statement = connection.createStatement();
    		int n = statement.executeUpdate(sql);
    		if(n > 0) {  // agr n ki value 0 se badi aai hai means data delete hua hai
    			System.out.println("Data Deleted");
    		}else {
    			System.out.println("User not found");
    		}
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}finally {
    		try {
    			if(statement != null) {
    				statement.close();
    			}
    			if(connection != null) {
    				connection.close();
    			}
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
}
