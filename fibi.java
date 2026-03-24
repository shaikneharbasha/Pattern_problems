class Main
 {
   public static void main(String[] args)
     {
            int  first=0,second=1,n=7,next;
                    System.out.print(first+" "+second);
                 for(int i=2;i<n;i++)
                      {
                          next=first+second;
                          
                           System.out.print(" "+next);
                                  first=second;
                                 second =next;
                                
                        }
                          
          }
 }