interface Payment
{
    void modeOfPayment();
    void displayMessage();
}

class UPI implements Payment{
    @Override
    public void modeOfPayment()
    {
        System.out.println("UPI payment");
    }

    @Override
    public void displayMessage()
    {
        System.out.println("Payment done via UPI");
    }
}

class CrediCard implements Payment{
    @Override
    public void modeOfPayment()
    {
        System.out.println("Credit card paymnet");
    }

    @Override
    public void displayMessage()
    {
        System.out.println("Payment done via Credit Card");
    }
}


class Paymentsystem {
    public static void main(String[] args) {
        
        UPI upi=new UPI();
        upi.modeOfPayment();
        upi.displayMessage();
    }
}
