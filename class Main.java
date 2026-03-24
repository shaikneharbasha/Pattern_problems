class Main
{
  public static void main(String[] args)
   {
            B b=new B();
              b.m1();
     }
  }
       Abstract class parent{
                void m1();
               }
        class B extends child{
             public void m1()
                  {
                     System.out.println("I am abstract class");
                   }
       }

          