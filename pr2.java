class Main
 {
   public static void main(String[] args)
     {
         int   rows=4 ,n;
         for(int r=1;r<=rows;r++)
            {
           for(int i=1;i<=rows-r;i++)
              {
                  System.out.print(" ");
               }
               for(int c=0;c<r;c++)
                {
                   n=9*c+3;
                 System.out.print(n+" ");
                   n=0;
                 }
              System.out.println();
            }
     }
}
      