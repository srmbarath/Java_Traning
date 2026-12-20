

//create a class Debitcard and 
// implment interface payment

interface Payment
{
    void pay(double amount);
    void display();
}
class Debitcard implements Payment{
    public void pay(double amount)
    {
        System.out.println(""+amount);
    }
    public void display()
    {
        System.out.println("Debit payment");
    }
    public static void main(String[] args) 
    {
        Debitcard d=new Debitcard();
        d.pay(5000);
        d.display();
    }
}