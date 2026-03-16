package tech.codehunt.logic;
import tech.codehunt.crud.Crud;
import tech.codehunt.dto.*;

import java.util.Scanner;

public class Logic {
	
	
	private final int INSERT_DATA = 1;
	private final int READ_DATA = 2;
	private final int UPDATE_DATA = 3;
	private final int DELETE_DATA = 4;
	private final int EXIT = 5;
	private final int MAX_ATTEMPTS = 3;
	
	
	private String Username;
	private String Password;
	private String FullName;
	private String Address;
	private int Salary;

    public void doStart() {
    	

        Scanner sc = new Scanner(System.in);
        int attempt = 0;

        while (true) {
            System.out.println("========Menu Driver=======");
            System.out.println("Press-1 : INSERT DATA");
            System.out.println("Press-2 : READ DATA");
            System.out.println("Pres"
            		+ "s-3 : UPDATE DATA");
            System.out.println("Press-4 : DELETE DATA");
            System.out.println("Press-5 : EXIT\n");

            System.out.print("Enter choice : ");
            int choice  = 0;
            
            
            try {
                choice = sc.nextInt();
                
                
                
            } catch (Exception e) {
                System.out.println("Invalid number! Please enter 1 to 5");
                sc.nextLine();
                attempt++;
                if(attempt >= MAX_ATTEMPTS) {
                	System.out.println("You reached the limit !");
                	sc.close();
                	return ;
                }
                continue;
            }
            
            
            if(choice < 1 || choice > 5) {
            	System.out.println("Invalid number! Please enter value between 1 to 5");
            	attempt++;
            	if(attempt >=MAX_ATTEMPTS) {
            		System.out.println("You reached the limit !");
            		sc.close();
                	return ;
                }
            }
            
            Crud crud = new Crud();
            
            switch(choice) {
            case INSERT_DATA:
            	System.out.println("***************Insert Data**************");
            	System.out.println("Enter Username : ");
            	Username  = sc.next();
            	
            	System.out.println("Enter Password : ");
            	Password  = sc.next();
            	
            	sc.nextLine();
            	
            	System.out.println("Enter FullName : ");
            	FullName  = sc.nextLine();
            	
            	System.out.println("Enter Address : ");
            	Address  = sc.next();
            	
            	System.out.println("Enter Salary : ");
            	Salary = sc.nextInt();
            	
            	EmployeeDTO employeeDTO = new EmployeeDTO(Username , Password , FullName , Address , Salary);
            	crud.insert(employeeDTO);
            	break;
            case READ_DATA:
                System.out.println("***************READ_DATA*****************");

                System.out.println("Enter Username: ");
                Username = sc.next();

                System.out.println("Enter Password: ");
                Password = sc.next();

                crud.read(Username, Password);
                break;

            case UPDATE_DATA:
            	System.out.println("***************UPDATE_DATA****************");
            	System.out.println("Enter Username: ");
                Username = sc.next();

                System.out.println("Enter salary: ");
                Salary = sc.nextInt();
            	crud.Update(Username, Salary);
            	
            	break;
            case DELETE_DATA:
            	System.out.println("***************DELETE_DATA******************");
            	System.out.println("Enter Username: ");
                Username = sc.next();
                crud.delete(Username);
            	break;
            case EXIT:
            	return ;	
            }
            
        }
    }
}
