import java.util.Scanner;
class datatypes
{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);   
        // System.out.println("Enter a:");
        // int a = sc.nextInt();
        // System.out.println("Enter b:");
        // int b = sc.nextInt();
        // System.out.println("sum :"+(a+b));
        
        System.out.println("User Details");
        System.out.println("Enter Name : ");
        String name=sc.nextLine();      
        System.out.println("Enter age :");
        int age= sc.nextInt();
        System.out.println("CGPA : ");
        float cgpa = sc.nextFloat();
        System.out.println("Grade :");
        String grade = sc.next();
        System.out.println("Student Details");
        System.out.println("Name:"+name+"\nAge :"+age+"\nCGPA :"+cgpa+"\nGrade: "+grade);
        sc.close();
    }
}