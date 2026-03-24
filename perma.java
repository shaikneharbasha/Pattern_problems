import java.util.Scanner;
class Main{
public static void main(String[]args)
{
       Scanner sc=new Scanner(System.in);
           int n=sc.nextInt();
           int r=sc.nextInt();
               int sum=1;
               int sum1=1;
             for(int i=n;i>=1;i--)
               {
                  sum=sum*i;
                }
             int s=n-r;
              for(int i=s;i>=1;i--)
               {
                  sum1=sum1*i;
                }
             int fact=sum/sum1;
              System.out.println(fact);
         }
}