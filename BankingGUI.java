import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BankingGUI extends JFrame implements ActionListener{

    JTextField t1,t2,t3;
    JTextArea area;

    JButton b1,b2,b3,b4,b5;

    BankDAO dao=new BankDAO();

    public BankingGUI(){

        setTitle("Online Banking System");

        setSize(500,500);

        setLayout(new FlowLayout());

        add(new JLabel("Account No"));

        t1=new JTextField(15);

        add(t1);

        add(new JLabel("Name"));

        t2=new JTextField(15);

        add(t2);

        add(new JLabel("Amount"));

        t3=new JTextField(15);

        add(t3);

        b1=new JButton("Create");

        b2=new JButton("Deposit");

        b3=new JButton("Withdraw");

        b4=new JButton("Balance");

        b5=new JButton("History");

        add(b1);

        add(b2);

        add(b3);

        add(b4);

        add(b5);

        area=new JTextArea(15,35);

        add(area);

        b1.addActionListener(this);

        b2.addActionListener(this);

        b3.addActionListener(this);

        b4.addActionListener(this);

        b5.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        try{

            int acc=Integer.parseInt(t1.getText());

            if(e.getSource()==b1){

                String name=t2.getText();

                double bal=Double.parseDouble(t3.getText());

                SavingsAccount s=new SavingsAccount(acc,name,bal);

                dao.createAccount(s);

                area.setText("Account Created");
            }

            if(e.getSource()==b2){

                dao.deposit(acc,Double.parseDouble(t3.getText()));

                area.setText("Amount Deposited");
            }

            if(e.getSource()==b3){

                dao.withdraw(acc,Double.parseDouble(t3.getText()));

                area.setText("Amount Withdrawn");
            }

            if(e.getSource()==b4){

                area.setText("Balance : "+dao.getBalance(acc));
            }

            if(e.getSource()==b5){

                area.setText(dao.getHistory(acc));
            }

        }

        catch(NumberFormatException ex){

            JOptionPane.showMessageDialog(this,
            "Enter valid numbers");
        }

        catch(Exception ex){

            JOptionPane.showMessageDialog(this,
            ex.getMessage());
        }

    }

    public static void main(String args[]){

        new BankingGUI();
    }
}