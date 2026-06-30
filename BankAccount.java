public class BankAccount {

    private int accountNo;
    private String name;
    private double balance;

    public BankAccount(int accountNo,String name,double balance){

        this.accountNo=accountNo;
        this.name=name;
        this.balance=balance;
    }

    public int getAccountNo(){

        return accountNo;
    }

    public void setAccountNo(int accountNo){

        this.accountNo=accountNo;
    }

    public String getName(){

        return name;
    }

    public void setName(String name){

        this.name=name;
    }

    public double getBalance(){

        return balance;
    }

    public void setBalance(double balance){

        this.balance=balance;
    }
}
