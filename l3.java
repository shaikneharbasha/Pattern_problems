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
              char ch='A';
          for(int r=1;r<=rows;r++)
            {
          
                for(int c=1;c<=cols;c++)
                  {
                         if(r%2!=0)
                           {
                              System.out.print(ch+" ");
                                ch++;
                           }
                        else
                          {
                            System.out.print((char)(ch+32)+" ");
                                  ch++;
                          }
                   }   
             
                 System.out.println();
             }
       }
  }
          