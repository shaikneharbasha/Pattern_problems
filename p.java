class Main
{
  public static void main(String[] args)
    {
       int rows=5;
       for(int r=rows;r>=1;r--)
         {
              for(int s=0;s<rows-r;s++)
                {
                   System.out.print(" ");
                 }
            for(int c=1;c<=r;c++)
               {
                  System.out.print(c);
                       
               }
            for(int i=r-1;i>=1;i--)
                {
              System.out.print(i);
          
                  }
            System.out.println();
         }
           for(int r=1;r<=rows;r++)
         {
              for(int s=0;s<rows-r;s++)
                {
                   System.out.print(" ");
                 }
            for(int c=1;c<=r;c++)
               {
                  System.out.print(c);
                       
               }
            for(int i=r-1;i>=1;i--)
                {
              System.out.print(i);
              }
               System.out.println();
          }
          
     
    }
}
                        
                           
                    
            
        