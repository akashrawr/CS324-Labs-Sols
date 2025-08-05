package CS324.presentation_layer;

import java.util.*;
import CS324.business_layer.*;

class UI{
	private BLcustomer cus;

	public UI(){
		cus = new BLcustomer();
	}

	private int choice;

	public int getChoice() {
		return choice;
	}

	public void setChoice(int choice) {
		this.choice = choice;
	}

	public void add_customer(){
		Scanner in = new Scanner(System.in);

		System.out.println("Enter id: ");
		cus.setCusId(in.next());

		System.out.println("Enter last name: ");
		cus.setLName(in.next());
		System.out.println("Enter first name: ");
		cus.setFName(in.next());

		try{
			cus.add();
			System.out.println("addition successful");
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	public void update_customer() {
	    Scanner in = new Scanner(System.in);

	    System.out.println("Enter id of customer to update: ");
	    cus.setCusId(in.next());

	    System.out.println("Enter new last name: ");
	    cus.setLName(in.next());

	    System.out.println("Enter new first name: ");
	    cus.setFName(in.next());

	    try {
	        cus.update();
	        System.out.println("update successful");
	    }
	    catch(Exception e) {
	        e.printStackTrace();
	    }
	}

	public void delete_customer(){
		//TODO...
		Scanner in = new Scanner(System.in);

		System.out.println("Enter id: ");
		cus.setCusId(in.next());
		try{
			cus.delete();
			System.out.println("deletion successful");
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	public void displayAllCustomers() {
	    try {
	        List<BLcustomer> customers = cus.getAllCustomers();
	        System.out.println("\n+---------------+---------------+---------------+");
	        System.out.println("| ID            | Last Name      | First Name    |");
	        System.out.println("+---------------+---------------+---------------+");
	        for (BLcustomer customer : customers) {
	            System.out.printf("| %-13s | %-13s | %-13s |\n",
	                customer.getCusId(), customer.getLName(), customer.getFName());
	        }
	        System.out.println("+---------------+---------------+---------------+\n");
	    } catch (Exception e) {
	        System.out.println("Error displaying customers: ");
	        e.printStackTrace();
	    }
	}

	public void print(){
	  Scanner in = new Scanner(System.in);

	  System.out.println("press 1 to add a customer");
	  System.out.println("press 2 to delete a customer");
	  System.out.println("press 3 to update a customer");
	  System.out.println("press 4 to exit an application");
	  choice = in.nextInt();

	  if (choice == 1){
	   this.add_customer();
	   displayAllCustomers();
	  }
	  else if (choice == 2){
	   this.delete_customer();
	   displayAllCustomers();
	  }
	  else if (choice ==3){
	   this.update_customer();
	   displayAllCustomers();
	  }
	  else if (choice ==4)
	  {
	   displayAllCustomers();
	   System.exit(0);
	  }
	  else{
	   displayAllCustomers();
	   System.exit(0);
	  }
	}
}
