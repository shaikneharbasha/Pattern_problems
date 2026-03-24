import java.util.Scanner;
class Main
{
  public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
       System.out.println("Enter no of rows");
       int rows=sc.nextInt();
         for(int r=rows;r>=1;r--)
            {
                  for(int i=rows-r;i>=1;i--)
                     {
                       System.out.print(" ");
                      }
                for(int c=1;c<=r;c++)
                   {
                      System.out.print("* ");
                    }
             
              System.out.println();
            }
     }
}
                      
      