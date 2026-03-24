import java.util.Scanner;
class Main
{
  public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
       System.out.println("Enter no of rows");
       int rows=sc.nextInt();
               int temp;
         for(int r=1;r<=rows;r++)
            {
                
                temp=rows-r+1; 
                for(int c=1;c<=r;c++)
                   {
                      System.out.print(temp);
                          temp++;
                    }
                  
             
              System.out.println();
            }
     }
}
                      