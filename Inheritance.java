package kse_package;

public class Inheritance {
	void work() {
        System.out.println("Employee is working");
//        int x=10;
//        int y=20;
//        System.out.println("z="+(x+y));
    }
}

class Manager extends Inheritance {
    void manage() {
        System.out.println("Manager is managing");
        
//        int a=10;
//        int b=20;
//        System.out.println("c="+(a+b));
    }

    public static void main(String[] args) {
        Manager m = new Manager();
        m.work();  
        m.manage();
    }

}
