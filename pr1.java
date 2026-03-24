class Main
 {
   public static void main(String[] args)
     {
         int   rows=4 ,n;
         for(int r=rows;r>=1;r--)
            {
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
          