import java.util.Scanner;
class Main{
public static void main(String[]args)
{
       Scanner sc=new Scanner(System.in);
           int n=sc.nextInt();
            int[] arr=new int[n];
              for(int i=0;i<n;i++)
               {
                   arr[i]=sc.nextInt();
               }
          boolean[] b=new boolean[n];
           for(int y=0;y<n;y++)
             {
                  if(b[y]==true){
                     continue;
                     }
                  int count=1;
                for(int x=y+1;x<n;x++)
                    {
                       if(arr[x]==arr[y])
                         {
                           b[x]=true;
                             count++;
                          }
                  }
               if(count>1)
                 {
                     System.out.println(arr[y]);
                  }
           }
   }
}