package Inheritance;

class Animal1 {
    void sound(){
        System.out.println("Animal Sound");
    }
}
class Cat extends Animal1 {
    void speak(){
        System.out.println("Cat Sound");
    }
}
class Kitty extends Cat{
    void sound1() {
        System.out.println("Meoowww");
    }
}
class Multi_lev{
    public static void main(String[] args){
        Kitty d = new Kitty();
        d.speak();
        d.sound();
        d.sound1();
    }
}
