package class_works;
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);
    }
}
public class ATMTest {
    static void main(String[] args) {
        double  balance  = 5000.0;
        double withdrawAmount = 7500.0;
        try{
            withdraw(balance,withdrawAmount);
        }
        catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());

        }
        finally{
            System.out.println("Transcation completed");

        }
    }
   static void withdraw(double balance,double amount) throws InsufficientBalanceException{
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        else{
            System.out.println("Withdrawl Succesfully. New Balance "+ (balance-amount));
        }
    }
}


