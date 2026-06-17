class A
{

}


class Test {
    public static void main(String[] args) {
        A t=new A();  // A class object  A class refernce
        A t1=new A()
        {

        };
        
    }
}


after Compiled  

A.class
Test.class
Test$1.class
C:\Users\LENOVO\OneDrive\Desktop\JAVAPROGRAMOOPS>javap Test$1
Compiled from "2.java"
class Test$1 extends A {
  Test$1();
}










class A
{7

}


class Test {
    public static void main(String[] args)
     {
        A t=new A();  // A class object  A class refernce
        A t1=new A()     // Test$1 class  object A refernce
        {

        };
        System.out.println(t.getClass()+"  "+t1.getClass());
        
    }
}


o/p:
C:\Users\LENOVO\OneDrive\Desktop\JAVAPROGRAMOOPS>java Test
class A  class Test$1






class A
{

}


class Test {
    public static void main(String[] args) {
        A t=new A();  // A class object  A class refernce
        A t1=new A()     // to create Test$1 class  then create Test$1 class  object  hold A refernce
        {

        };
        System.out.println(t.getClass()+"  "+t1.getClass());
        
    }
}


o/p:
C:\Users\LENOVO\OneDrive\Desktop\JAVAPROGRAMOOPS>java Test
class A  class Test$1




class A
{
     void show()
     {
           System.out.println("show mwthod A ");
     }
}


class Test {
    public static void main(String[] args) {
        A t=new A();  // A class object  A class refernce
        A t1=new A()     // to create Test$1 class  then create Test$1 class  object  hold A refernce
        {

        };
        t.show();
        t1.show();
        
    }
}



o/p:
show method A 
show method A



class A
{
     void show()
     {
           System.out.println("show mwthod A ");
     }
}

class Test {
    public static void main(String[] args) {
        A t=new A();  // A class object  A class refernce
        A t1=new A()     // to create Test$1 class  then create Test$1 class  object  hold A refernce
        {
           void show()
             {
            System.out.println("show mwthod override ");
             }
        };
        t.show();
        t1.show();
        
    }
}

o/p:
show mwthod A
show mwthod override



abstract class A
{
    abstract void show();
     
}


class Test {
    public static void main(String[] args) {
        
        A t1=new A()     // to create Test$1 class  then create Test$1 class  object  hold A refernce
        {
          void show()
          {
             System.out.println("show method ");
          } 
        };
   
        t1.show();
        
    }
}




o/p:
show method 






interface A
{
    abstract void show();
     
}


class Test {
    public static void main(String[] args) {
        
        A t1=new A()     // to create Test$1 class  then create Test$1 class  object  hold A refernce
        {
         public  void show()
          {
             System.out.println("show method ");
          } 
        };
   
        t1.show();
        
    }
}








interface A
{
    abstract void show();
     
}
class B
{
    void disp(A ob)
    {
       ob.show();
    }
}

class Test {
    public static void main(String[] args) {
        
       A obj=new A()
       {
           public void show()
           {
             System.out.println("show method ");
           }
       };
      // obj.show();  correct
        B t=new B();
        t.disp(obj);
        
    }
}

o/p:
show method







interface A
{
    abstract void show();
     
}
class B
{
    void disp(A ob)
    {
       ob.show();
    }
}

class Test {
    public static void main(String[] args) {
          B t=new B();
          t.disp(new A()
       {
           public void show()
           {
             System.out.println("show method ");
           }
       });
     
      
        
        
    }
}