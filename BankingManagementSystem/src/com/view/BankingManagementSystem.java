package com.view;
import java.util.Scanner;
import com.controller.BankingController;
public class BankingManagementSystem {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		BankingController controller = new BankingController();
		while(true) {
			System.out.println("***************************************************");
			System.out.println("******************Welcome to***********************");
			System.out.println("************BANKING MANAGEMENT SYSTEM**************");
			System.out.println("***************************************************");
			System.out.println("**************1. Create Customer*******************");
			System.out.println("**************2. Create Account********************");
			System.out.println("**************3. Deposit Ammount*******************");
			System.out.println("**************4. Withdraw Ammount******************");
			System.out.println("**************5. Check Balance*********************");
			System.out.println("**************6. View Accounts*********************");
			System.out.println("**************7. Exit         *********************");
			System.out.println("***************************************************");
			int choice = scanner.nextInt();	
			switch(choice) {
			case 1:
				System.out.println("Enter customer id:");
				String id = scanner.next();
				System.out.println("Enter customer name:");
				String name = scanner.next();
				controller.createCustomer(id, name);
				break;
			case 2:
				System.out.println("Enter account type:");
				String type = scanner.next();
				System.out.println("Enter customer id:");
				String cus_id = scanner.next();
				System.out.println("Enter account number:");
				String acc_number = scanner.next();
				System.out.println("Enter initial balance:");
				double balance = scanner.nextDouble();
				controller.createAccount(type, cus_id, acc_number, balance);
				break;
			case 3:
				System.out.println("Enter account number:");
				String dep_number = scanner.next();
				System.out.println("Enter amount:");
				double dep_amount = scanner.nextDouble();
				controller.depositAmount(dep_number, dep_amount);
				break;
			case 4:
				System.out.println("Enter account number:");
				String with_number = scanner.next();
				System.out.println("Enter amount:");
				double with_amount = scanner.nextDouble();
				controller.withdrawAmount(with_number, with_amount);
				break;
			case 5:
				System.out.println("Enter account number:");
				String check_number = scanner.next();
				controller.checkBalance(check_number);
				break;
			case 6:
				controller.getAllAccounts();
				break;
			case 7:
				System.exit(0);
			default :
					System.out.println("Enter valid choice");
					break;
			   }
			}
         }
      }
