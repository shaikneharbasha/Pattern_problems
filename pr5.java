class Main
 {
   public static void main(String[] args)
     {
         int   rows=5,start=1,diff;
                  for(int r=rows;r>=1;r--)
                    {   
                         start=15;
                         diff=3;
                       for(int c=1;c<=r;c++)
                         {
                              
                               
                              System.out.print(start+" ");
                                  start=start-diff;
                                       
                                       
                           }
                          System.out.println();
                     }
    }
}