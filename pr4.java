class Main
 {
   public static void main(String[] args)
     {
         int   rows=4,odd=1;
                  for(int r=1;r<=rows;r++)
                    {   
                         odd=1;
                       for(int c=1;c<=r;c++)
                         {
                               
                              System.out.print(odd);
                                    odd=odd+2;
                           }
                          System.out.println();
                     }
    }
}