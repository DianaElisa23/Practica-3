import java.util.Date;

public class Cuenta {
    private int id;
    private double balance = 0;
    private double annualInterestRate = 0;

    public Cuenta(int id, double balance, double annualInterestRate) {
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public double getMonthlyInterestRate(double annualInterestRate){
        return annualInterestRate / 12;
    }
     
    public double getMonthlyInterest(){
        return balance * getMonthlyInterestRate(annualInterestRate);
    }

    public double withdraw(){
        return balance --;
    }

    public double deposit(){
        return balance ++;
    }

}
