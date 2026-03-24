class Main
 {
   public static void main(String[] args)
     {
         int   rows=4 ,diff=6,start;
             for(int r=rows;r>=1;r--)
               {
                    start=25;
                     diff=6;
                  for(int c=1;c<=r;c++)
                    {
                        System.out.print(start);
                            start=start-diff;
                              
                      }
                         
                   System.out.println();
                }
     }
}