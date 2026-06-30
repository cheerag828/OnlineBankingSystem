import java.sql.*;

public class BankDAO {

    Connection con=DBConnection.getConnection();

    public void createAccount(BankAccount b){

        try{

            PreparedStatement ps=con.prepareStatement(
            "insert into account values(?,?,?)");

            ps.setInt(1,b.getAccountNo());
            ps.setString(2,b.getName());
            ps.setDouble(3,b.getBalance());

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e);
        }
    }

    public void deposit(int acc,double amt){

        try{

            PreparedStatement ps=con.prepareStatement(
            "update account set balance=balance+? where accountNo=?");

            ps.setDouble(1,amt);
            ps.setInt(2,acc);

            ps.executeUpdate();

            addTransaction(acc,"Deposit",amt);

        }catch(Exception e){

            System.out.println(e);
        }
    }

    public void withdraw(int acc,double amt){

        try{

            PreparedStatement ps=con.prepareStatement(
            "update account set balance=balance-? where accountNo=? and balance>=?");

            ps.setDouble(1,amt);
            ps.setInt(2,acc);
            ps.setDouble(3,amt);

            ps.executeUpdate();

            addTransaction(acc,"Withdraw",amt);

        }catch(Exception e){

            System.out.println(e);
        }
    }

    public double getBalance(int acc){

        double bal=0;

        try{

            PreparedStatement ps=con.prepareStatement(
            "select balance from account where accountNo=?");

            ps.setInt(1,acc);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                bal=rs.getDouble(1);
            }

        }catch(Exception e){

            System.out.println(e);
        }

        return bal;
    }

    public String getHistory(int acc){

        String s="";

        try{

            PreparedStatement ps=con.prepareStatement(
            "select * from transactions where accountNo=?");

            ps.setInt(1,acc);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                s+=rs.getString("type")+"  ";

                s+=rs.getDouble("amount")+"  ";

                s+=rs.getTimestamp("date")+"\n";
            }

        }catch(Exception e){

            System.out.println(e);
        }

        return s;
    }

    private void addTransaction(int acc,String type,double amt){

        try{

            PreparedStatement ps=con.prepareStatement(
            "insert into transactions(accountNo,type,amount) values(?,?,?)");

            ps.setInt(1,acc);

            ps.setString(2,type);

            ps.setDouble(3,amt);

            ps.executeUpdate();

        }catch(Exception e){

            System.out.println(e);
        }
    }
}