import java.util.Scanner;
class Main
{
   public static void main(String[] args)
    { 
          
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter no of rows");
               int rows=sc.nextInt();
                int temp,rev=0;
              for(int r=1;r<=rows;r++)
                 { 
                for(int i=1;i<=rows-r;i++)
                       {
                          System.out.print(" ");
                        }
                       for(int c=1;c<=r;c++)
                        {
                           System.out.print(c);
                            }
                    
                      for(int c=r-1;c>=1;c--)
                          {    
                              System.out.print(c);
                                 
                             
                                
                               
                           }
                            
                        System.out.println();
                   }
      }
}