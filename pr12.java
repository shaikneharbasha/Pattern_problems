class Main
 {
   public static void main(String[] args)
     {
         int   rows=5;
                  for(int r=1;r<=rows;r++)
                      {
                   for(int i=1;i<=rows-r;i++)
                       {
                          System.out.print(" ");
                        }
                            
                          for(int c=1;c<=r;c++)
                             {
                                System.out.print("*");
                                 if(c<r)
                                  {
                                     System.out.print("_");
                                  }
                                   
                              }
                                   System.out.println();
                        }
        }
}