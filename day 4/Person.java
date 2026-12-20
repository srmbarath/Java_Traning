class Person
{
    int id;
    String name;
    int age;

    Person(int id,String name,int age)
    {
        this.id=id;
        this.name=name;
        this.age=age;
    }
    void display()
    {
        System.out.println("Id "+id);
        System.out.println("Name "+name);
        System.out.println("age: "+age);
    }
}
class Dancer extends Person
{
    String type;
    Dancer(int id,String name,int age,String type)
    {
        super(id,name,age);
        this.type=type;
    }
    void displayDance()
    {
        display();
        System.out.println("Type: "+type);

    }
    public static void main(String[] args)
    {
        Dancer d=new Dancer(1,"abc",25,"western");
        d.displayDance();
    }
}