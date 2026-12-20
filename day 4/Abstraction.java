// abstract class A
// {
//     abstract void display();

//     void calculate()
//     {
//         int a = 10;
//         int b = 20;
//         System.out.println(a + b);
//     }
// }

// class B extends A
// {
//     @Override
//     void display()
//     {
//         System.out.println("child of A");
//     }
// }


interface A
{
    void calculate(int a, int b);
    void display();
}

class Child implements A
{
    @Override
    public void calculate(int a, int b)
    {
        System.out.println("" + (a + b));
    }

    @Override
    public void display()
    {
        System.out.println("From child class");
    }
}

class Abstraction
{
    public static void main(String[] args)
    {
        Child child = new Child();

        child.calculate(10, 10);
        child.display();
    }
}