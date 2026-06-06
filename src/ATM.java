import java.util.Scanner;
import java.util.ArrayList;


class ATM{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<BankAccount> accounts = new ArrayList<>();
        accounts.add(new SavingsAccount("13673", "4192",0));
        accounts.add(new SavingsAccount("23679", "4162",0));
        accounts.add(new CurrentAccount("22352", "9176", 0));
        accounts.add(new CurrentAccount("22752", "1485", 0));
        accounts.add(new CurrentAccount("28652", "1999", 0));
        accounts.add(new CurrentAccount("27642", "9672", 0));
        accounts.add(new CurrentAccount("12358", "3176", 0));

        System.out.println("WELCOME TO GCB BANK ATM!");

        System.out.print("Enter your account number: ");
        String enteredAccountNumber = scanner.nextLine();

        System.out.print("Enter your pin: ");
        String enteredAccountPin = scanner.nextLine();

        BankAccount activeAccount = null;

        for ( BankAccount account : accounts){
            if(account.verifyCredentials(enteredAccountNumber,enteredAccountPin)){
              activeAccount = account;
              break;
            }
        }

        if (activeAccount == null){
            System.out.println("Invalid account number or pin");
            return;
        }

        System.out.println("\n Login Successful! Welcome to your account!");
        boolean running = true;

        while (running){
          System.out.println("\n Please select an option (1-4):");
          System.out.println("1. Check Balance ");
          System.out.println("2. Deposit Money ");
          System.out.println("3. Withdraw Money ");
          System.out.println("4. Exit ");

          int choice = scanner.nextInt();
          scanner.nextLine();

          switch(choice){
              case 1:
                  System.out.printf("Your current balance is $%.2f%n", activeAccount.getBalance());
                  break;
              case 2:
                  System.out.println("Enter Deposit amount $");
                  double depositAmount = scanner.nextDouble();
                  scanner.nextLine();
                  activeAccount.deposit(depositAmount);
                  break;
              case 3:
                  System.out.println("Enter withdrawal amount $");
                  double withdrawalAmount = scanner.nextDouble();
                  scanner.nextLine();
                  activeAccount.withdraw(withdrawalAmount);
                  break;
              case 4:
                  System.out.println("Thank you for using GCB Bank ATM. Have a nice day!");
                  running = false;
                  break;
              default:
                  System.out.println("Invalid choice. Please select a valid option (1-4).");

          }

        }
        scanner.close();





    }
}