class Main
  {
    public static void main(String[] args)
     {
      String s="CodingHub";
         char[] ch=s.toCharArray();
          
       for(int x=0;x<ch.length;x++)
          {
             
       for(int r=ch[x];r<ch.length;r++)
            {
         for(int c=ch[x];c<ch.length;c++)
            {
                 if(r==c)
               {
              System.out.print(ch[x]);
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
     }