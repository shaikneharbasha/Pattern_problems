import java.util.Scanner;
class Main
{
   public static void main(String[] args)
    { 
          
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter no of rows");
               int rows=sc.nextInt();
        System.out.println("Enter no of colums");

        int cols=sc.nextInt();
          for(int r=1;r<=rows;r++)
            {
          
               for(int c=1;c<=cols;c++)
                  {
                         if(r==c || r+c==rows+1)
                           {
                           System.out.print(c+" ");
                             
                            }
                        else
                          {
                             System.out.print(" ");
                          }
                             
                  }
                   
             
                 System.out.println();
             }
       }
  }
                     
