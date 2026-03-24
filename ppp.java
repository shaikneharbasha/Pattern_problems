class Main
{
   public static void main (String[] args)
     {
        String s="codinghub";
        char[] a=s.toCharArray();
         int rows=a.length;
         int cols=a.length;
         for(int r=0;r<rows;r++)
           {
              for(int c=0; c<cols;c++)
              {
                  if(r==c || r+c==rows-1)
                   {
                      System.out.print(a[c]);
                     
                    }
                  else
                    {
                        System.out.print(" ");
                     }
                 }

                 System.out.println();
             
         }
    }
}  
     

          