
class Operator_cl{
    public static void main(String[]arg){
        //int a=10;
        // int value=20;
        // int 1a=10;
        // int #a=20;
        // naming convention
        // camelCase
        // String userfullName;
        // snake_case
        // String user_full_name;
        // operation in java
        // Arithmetic operators
        // +,-,*,/,%
        // Relational operator or comparison operator
        // <,>,==,<=,>=
        // increment and decrement operator
        // preincrement(++p) and postincrement(p++)
        // predecrement(--p) and postdecrement(p--)
        // // control Statement
        // // 1.if
        // System.out.println("Enter AGE:");
        // int age=sc.nextInt();
        // if (age<18)
        // {
        //     System.out.println("User cant vote");
        // }
        // else{
        //     System.out.println("User can vote");
        // }
        // 2.if_else
        // 3.if_elseif_else (ladder_if_else)
        // Scanner sc=new Scanner(System.in);
        // String day ="wednesday";
        // if(day=="Friday")
        //     {
        //         System.out.println("It is first leave");
        //     }
        //     else if(day=="Saturday")
        //     {
        //         System.out.println("Secomnd leave");
        //     }
        //     else if(day=="Sunday")
        //     {
        //         System.out.println("third leave");
        //     }
        //     else
        //     {
        //         System.out.println("no leave");
        //     }
        // int age=18;
        // boolean is_citizen=true;
        // if(age>=18)
        // {
        //     if(is_citizen)
        //     {
        //         System.out.println("user can vote");
        //     }
        //     else
        //     {
        //         System.out.println("Age is valid but not citizen");
        //     }
        // }
        // else
        // {
        //     System.out.println("user can't vote");
        // }
    // loop
    // for
    // from where to start where to end and how many steps need to take
    // for (int i=0;i<=10;i++)
    // {
    //     System.out.print(i+"");
    // }
    // // while
    // int i=0;
    // while(i<=10)
    // {
    //     System.out.println(i+" ");
    //     i++;
    // }
    // do_while
    // it run atleast one time before checking the condition
    // int i=11;
    // do{
    //     System.out.println(i+" ");
    //     i++;
    // }while(i<=10);
    // for(int i=0;i<=10;i++)
    // {
    //     System.out.print(i+"");
    //     if(i==5)
    //     {
    //         break;
    //     }
    // }
    // System.out.println("");
    // for(int i=0;i<=10;i++)
    // {
    //     if(i==5)
    //         {
    //             continue;
    //         }
    //     System.out.print(i+"");    
    // }
    // AND-&& BOTH NEED TO BE TRUE
    // OR-// ANY ONE CAN BE TRUE STATEMENT WILL BE TRUE 
    // NOT-! INVERSE THE CONDITION
    int age =22;
    boolean driving_license=true;
    if (age>=18 && driving_license==true)
    {
        System.out.println("User can drive");
    }
    else
    {
        System.out.println("user can't drive");

    }
    // or condition
    if (age>=18 || driving_license==true)
    {
        System.out.println("User can drive");
    }
    else
    {
        System.out.println("user can't drive");

    }
    // not condition
    if (driving_license)
    {
        System.out.println("user can drive");
    }
    else
    {
        System.out.println("user can't drive");

    }
    }
}