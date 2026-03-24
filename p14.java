import java.util.Scanner;
class Main
{
  public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
       System.out.println("Enter no of rows");
       int rows=sc.nextInt();
               int temp=1;
         for(int r=1;r<=rows;r++)
            {
                
              
                for(int c=1;c<=r;c++)
                   {
                           
                        if(c==1 || r==rows || r==c)
                         {
                       System.out.print(c+" ");
                            
                           }

                         else{
                           System.out.print("  ");
                             }
                          temp++;

                            
                    }
                  
          
              System.out.println();
            }
     }
}
         