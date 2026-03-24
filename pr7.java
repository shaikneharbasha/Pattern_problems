class Main
 {
   public static void main(String[] args)
     {
         int   rows=4,start=1,diff;
                  for(int r=rows;r>=1;r--)
                    {   
                         start=8;
                         diff=r+1;;
                       for(int c=1;c<=r;c++)
                         {
                              
                               
                              System.out.print(start+" ");
                                  start=start+diff;
                                    diff--;
                                       
                                       
                           }
                          System.out.println();
                     }
    }
}