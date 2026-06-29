package Inheritance;

class Sample1 {
    int x = 10;
}
class Demo1 extends Sample1{
    int y = 20;
}
class Demo2 extends Sample1 {
    int a = 30;
}
class Test extends Demo1{
    int z = 40;
}
public class Hybrid {
    public static void main(String[] args) {
        System.out.println("*****Single level*****");
        Demo1 d1 = new Demo1();
        System.out.println(d1.x);
        System.out.println(d1.y);
        System.out.println("****Multi level****");
        Test d2 = new Test();
        System.out.println(d2.x);
        System.out.println(d2.y);
        System.out.println(d2.z);
        System.out.println("****Hierarchical****");
        System.out.println(d1.x);
        System.out.println(d1.y);
        Demo2 d3 = new Demo2();
        System.out.println(d3.x);
        System.out.println(d3.a);

    }
}
