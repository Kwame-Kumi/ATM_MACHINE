public class SavingsAccount extends BankAccount{
    private int withdrawalsLeft =3;

    public SavingsAccount(String accountNumber, String pin, double balance){
        super(accountNumber, pin, balance);
    }

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.printf("You have successfully deposited $%.2f%n to Saving", amount);
        }
    }

    @Override
    void withdraw(double amount){
          if(withdrawalsLeft <= 0){
              System.out.println("You have reached the maximum number of withdrawals");
          }else if (amount > 0  &&  amount <= getBalance()){
             setBalance(getBalance() - amount);
             withdrawalsLeft--;
              System.out.println("Successfully withdrawn $%.2f%n" + amount);
              System.out.println("Your balance is now $%2.f%n" + getBalance());
          }else{
              System.out.println("Error: Insufficient fund or Invalid amount");
          }
    }
}
