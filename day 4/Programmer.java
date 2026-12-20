class Programmer 
{
    int id;
    String name;
    String contact;
    Programmer(int id,String name,String contact)
    {
        this.id=id;
        this.name=name;
        this.contact=contact;
    }
    void displayProgrammer()
    {
        System.out.println("ID :"+id);
        System.out.println("Name :"+name);
        System.out.println("contact :"+contact);
    }
}
interface Senior
{
    int experience=5;
    void displaySenior();
}
interface Intern
{
    int project=8;
    void displayIntern();
}
class Developer extends Programmer implements Senior,Intern
{
    Developer(int id,String name,String contact)
    {
        super(id,name,contact);
    }
    public void displaySenior()
    {
        System.out.println("Experience:"+experience);
    }
    public void displayIntern()
    {
        System.out.println("Project: "+project);
    }

    public static void main(String[] args) {
        Developer d= new Developer(1,"abc","9876543210");
        d.displayProgrammer();
        d.displayIntern();
        d.displaySenior();
    }
}