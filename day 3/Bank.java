//Q2

// create a class bank account with private attribute
//acc_number,holder and balance
//make all attribute private 
//create a setter and getter fro those attribute
//create a method deposit having paramtere amount and withdraw 
//withdraw not allowed if insufficient balance and no negative balance at end

class Bank 
{
    private String name;
    private int number;
    private double balance;
    public void setAcc(int number)
    {
        this.number=number;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setBalance(double balance)
    {
        if(balance>0)
        {
            this.balance=balance;
        }
        else
        {
            System.out.println("Insufficient balance");
        }
    }

    public int getAcc()
    {
        return number;
    }
    public String getName()
    {
        return name;
    }
    public double getBalance()
    {
        return balance;
    }
    public void deposit(double amount)
    {
        if(amount>0)
        {
            balance=balance+amount;
            System.out.println("Deposited amount: "+amount);
        }
        else
        {
            System.out.println("No amount");
        }
    }
    public void withdraw(double amount)
    {
        if(amount<0)
        {
            System.out.println("Error");
        }
        else if(amount>balance)
        {
            System.out.println("Insufficient balance");
        }
        else
        {
            balance=balance-amount;
            System.out.println("Withdraw: "+amount);
        }
    }
    public void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Number: "+number);
        System.out.println("Balance: "+balance);
    }

    public static void main(String[] args) 
    {
        Bank b=new Bank();
        b.setAcc(1001);
        b.setBalance(15236);
        b.setName("abc");
        b.display();
        b.deposit(2000);
        b.withdraw(3456);  
        System.out.println("Final_Balance: "+b.getBalance());      
    }
}