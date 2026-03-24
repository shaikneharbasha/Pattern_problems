class Main
 {
   public static void main(String[] args)
     {
         int   rows=4,start,diff;
                  for(int r=rows;r>=1;r--)
                      {
                            start=9;
                              diff=5;
                          for(int c=1;c<=r;c++)
                             {
                                System.out.print(start+" ");
                                   start=start+diff;
                                        diff++;
                               }
                                   System.out.println();
                        }
        }
}