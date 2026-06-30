public class Transaction {

    private int accountNo;
    private String type;
    private double amount;

    public Transaction(int accountNo,String type,double amount){

        this.accountNo=accountNo;
        this.type=type;
        this.amount=amount;
    }

    public int getAccountNo(){

        return accountNo;
    }

    public String getType(){

        return type;
    }

    public double getAmount(){

        return amount;
    }
}