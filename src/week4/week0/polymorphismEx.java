package week4.week0;

class mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class polymorphismEx {
    public static void main(String[] args) {
        mat obj = new mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}
/*
polymorphism - 2types
compileTime polymorphism (method overloading)
Runtime polymorphism (method overriding)
compileTime polymorphism (method overloading)
--------------------------------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
-------------------------------------------------------------------------
 #Runtime polymorphism (method overriding)
 -------------------------------------------------------------------------
 multiple class
 method name should be same
return type should be same
no of parameters should be same
 */