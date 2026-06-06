abstract class BankAccount {
   private String accountNumber;
   private String pin;
   private double balance;

   public BankAccount(String accountNumber, String pin, double balance){
       this.accountNumber = accountNumber;
       this.pin = pin;
       this.balance = balance;
   }

   public boolean verifyCredentials(String inpAccNumber, String inpPin){
    return this.accountNumber.equals(inpAccNumber) && this.pin.equals(inpPin);
   }

   public double getBalance(){
       return balance;
   }

   protected void setBalance(double newBalance){
       this.balance = newBalance;
   }

   abstract void withdraw(double amount);
   abstract void deposit(double amount);


}
