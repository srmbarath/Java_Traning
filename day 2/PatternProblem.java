

class PatternProblem 
{
    public static void main(String[] args) 
    {
        
        //normal loop

        // int n=5;
        // for (int i=0;i<n;i++)
        // {
        //         System.out.println("*");
        //         System.out.print("  * ");
        // }
        //println-vertical
        //print-horizontal

        //square pattern

        // int a=5;
        // for (int i=0;i<a;i++)
        // {
        //     for(int j=1;j<a;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //right angle triangle

        // int b=5;
        // for(int i=0;i<b;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }

        //equilateral triangle

        // int c=5;
        // for(int i=0;i<=c;i++)
        // {
        //     for(int j=i;j<c;j++)
        //     {
                
        //         System.out.print(" ");
        //     }
        //     for(int j=0;j<(2*i-1);j++)
        //     {    
        //         System.out.print("*");
        //     }
        // System.out.println();
        // }

        //when using function

        // Scanner sc=new Scanner(Syystem.in);
        // int n=sc.nextInt();
        // squarepattern(n);

        //number pattern

        // int a=1;
        // int r=3;
        // int c=3;
        // for (int i=0;i<r;i++)
        // {
        //     for(int j=0;j<c;j++)
        //     {
        //         System.out.print(a+" ");
                
        //     }
        //     a++;
        //     System.out.println();
        // }

        // 1 to 9 pattern

        // int a=1;
        // for(int i=0;i<3;i++)
        // {
        //     for (int j=0;j<3;j++)
        //     {
        //         if(a<=3)
        //         {
        //             System.out.print(a+" ");
        //         }
        //         else if (a>=4 && a<=6)
        //         {
        //             System.out.print(a+" ");
        //         }
        //         else if(a>=7 && a<=9)
        //         {
        //             System.out.print(a+" ");
        //         }
        //     a++;
        //     }
        // System.out.println();
        // }

        // or method different
        
        // int a=1;
        // for(int i=0;i<3;i++)
        // {
        //     for(int j=0;j<3;j++)
        //     {
        //         System.out.print(a+" ");
        //         a++;
        //     }
        // System.out.println();
        // }

        //  number pattern right angle
       
        // int q=1;
        // int t=4;
        // for(int i=0;i<t;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print(q+" ");
        //         q++;
        //     }
        //     System.out.println("");
        // }

        // int q=1;
        // int t=4;
        // for(int i=0;i<t;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print(q+" ");
        //     }
        //     q++;
        //     System.out.println("");
        // }


        // for(int i=0;i<=4;i++)
        // {
        //     for(int j=1;j<=i;j++)
        //     {
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        // for(int i=0;i<=4;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print((i+j)%2+" ");

        //     }
        //     System.out.println();
        // }


        // for(int i=0;i<=4;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print((i+j+1)%2+" ");

        //     }
        //     System.out.println();
        // }

        // for(int i=0;i<=4;i++)
        // {
        //     for(int j=0;j<=4;j++)
        //     {
        //         if(i==0 || i==4 || j==0 || j==4)
        //         {
        //             System.out.print("* ");
        //         }
        //         else
        //         {
        //             System.out.print("  ");
        //         }
        //     }
        // System.out.println( );
        // }

        //Factorial method

        // int n=5;
        // int fact=1;
        // for(int i=1;i<=n;i++)
        // {
        //     fact*=i;
        // }
        //  System.out.println("Factorial "+fact);

        //factorial pattern

        int n=5;
        for(int i=1;i<=n;i++)
        {
            int fact=1;
            for(int j=1;j<=i;j++)
            {
                fact*=j;
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print(fact+" ");
            }
        System.out.println();
        }
    }
}