package com.oops_javaa;

class Test1 {
    static String name ;
    Test1(String name){
        Test1.name = name ;
    }
}

public class InnerClass {
    static class Test{
        String name ;
        Test(String name){this.name = name ;
            System.out.println("Object created successfully ! inside the innerclass as it is defined with the keyword static !");}
    }

    static void main(String[] args) {
        Test a = new Test("Rahul") ;

        Test1 b = new Test1("Kunal");
        Test1 c = new Test1("Ajay") ;
        System.out.println(b.name+" "+c.name);// Ajay for both since the variable inside the class is static
    }
}
