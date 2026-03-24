import java.util.Scanner;
class Main
{
  public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
       System.out.println("Enter no of rows");
       int rows=sc.nextInt();
               char temp='A';
         for(int r=1;r<=rows;r++)
            {
                
                
                for(int c=1;c<=r;c++)
                   {
                      System.out.print(temp);
                          temp++;
                    }
                  
             
              System.out.println();
            }
     }
}
         