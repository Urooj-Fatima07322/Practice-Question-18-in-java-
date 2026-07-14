public class Bank1 {
    private int pin;
    private int bankAcountNo;
    private int balance;

    public Bank1(int pin, int bankAcountNo, int balance) {
        if((pin > 0) && (bankAcountNo > 0) && (balance > 0)){
             this.pin = pin;
             this.bankAcountNo = bankAcountNo;
             this.balance = balance;
        } else {
            System.out.println("Pin, Bank Account Number and Balance must be positive.");
        }
    }

    public int deposit(int amount){
        if(amount > 0){
            balance += amount;
            return balance;
        } else {
            System.out.println("Deposit amount must be positive.");
            return balance;
        }
    }

    public int withdraw(int amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            return balance;
        } else {
            System.out.println("Withdrawal amount must be positive and less than or equal to balance.");
            return balance;
        }
    }

    public void displayBalance(){
        System.out.println("Current Balance: " + balance);
    }

    public void setPin(int pin) {
        if(pin > 0){
             this.pin = pin;
        } else {
            System.out.println("Pin must be positive.");
        }
    }

    public int getPin() {
        return pin;
    }

    public void setBankAcountNo(int bankAcountNo) {
        if(bankAcountNo > 0){
             this.bankAcountNo = bankAcountNo;
        } else {
            System.out.println("Bank Account Number must be positive.");
        }
    }

    public int getBankAcountNo() {
        return bankAcountNo;
    }

    public void setBalance(int balance) {
        if(balance > 0){
             this.balance = balance;
        } else {
            System.out.println("Balance must be positive.");
        }
    }

    public int getBalance() {
        return balance;
    }
}

class BankTest {
    public static void main(String[] args) {
        Bank1 bankAccount = new Bank1(1234, 567890, 1000);
        bankAccount.displayBalance();

        bankAccount.deposit(500);
        bankAccount.displayBalance();

        bankAccount.withdraw(200);
        bankAccount.displayBalance();
    }
}
