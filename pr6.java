class Main{
   public static void main(String[] args)
    {
        parent p1=new parent(10,"Nehar");
        parent p2=new parent(11,"Yeswanth");
            p1.m1();
            p2.m1();
            parent.clg="vvit";
     }
   }
   
           
class parent
  {
      int age;
       String name;
    static String clg="kits";

   
    parent(int a,String b)
     {
         age=a;
         name=b;
     }
    void m1()
     {

     System.out.print(age);
      System.out.print(name);
     
      System.out.print(clg);
       System.out.println();

      }
  
   }