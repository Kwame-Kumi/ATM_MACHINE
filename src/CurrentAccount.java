class CurrentAccount extends BankAccount {

  public CurrentAccount(String accountNumber, String pin, double balance){
      super(accountNumber, pin,balance);
  }

    @Override
    void deposit(double amount) {
        if (amount > 0){
            double newBalance = getBalance() + amount;
            setBalance(newBalance);
            System.out.printf("Successfully deposited $%.2f%n" , amount);
            System.out.printf("Your balance is now $%.2f%n" ,getBalance());
        }else{
            System.out.println("Invalid deposit amount");
        }
    }

    @Override
    void withdraw(double amount){
      if (amount>0 && amount <= getBalance()){
          double newBalance = getBalance() - amount;
          setBalance(newBalance);
          System.out.printf("Successfully withdrawn $%.2f%n" , amount);
          System.out.printf("Your balance is now $%.2f%n" , getBalance());
      }else{
          System.out.println("Error: Insufficient fund or Invalid amount");
      }
    }



}
