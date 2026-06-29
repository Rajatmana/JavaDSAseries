package Method;

public class Student {
    public static void details(String name, int id, char sec, int fees) {
        System.out.println("name: "+name);
        System.out.println("id: "+id);
        System.out.println("sec: "+sec);
        System.out.println("fees: "+fees);
    }

    public static void main(String[] args) {
        details("Rajat", 1295, 'D', 30000);
    }
}
