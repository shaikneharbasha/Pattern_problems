import java.util.Scanner;
class Main{
public static void main(String[]args)
{
       Scanner sc=new Scanner(System.in);
          int n=sc.nextInt();
           String[] arr=new String[n];
          for(int i=0;i<n;i++){
               arr[i]=sc.next();
                  }
             String pre=arr[0];
                   int i=1;
                  while(i<n)
                    {
                       while(arr[i].indexOf(pre)!=0)
                          {
                              pre=pre.substring(0,pre.length()-1);
                                 if(pre.isEmpty()){
                                      System.out.println("-1");
                                         return;
                            }
                      }
                         i++;
                      }
                         System.out.println(pre);
                       }
                    }
                       
                       