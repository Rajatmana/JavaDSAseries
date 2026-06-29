package Inheritance;

class Animal {
    void sound(){
        System.out.println("Animal Sound");
    }
}
class Dog extends Animal {
    void speak(){
        System.out.println("Dog Sound");
    }

}
class Single_lev{
    public static void main(String[] args){
        Dog d = new Dog();
        d.speak();
        d.sound();
    }
}