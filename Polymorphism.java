package kse_package;

import kse_package.B.main;

public class Polymorphism {
	int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class AdvancedMath extends Polymorphism {
	
//	override lets you make changes after declaring and initializing variables 
    @Override
    int add(int a, int b) {
        return a + b + 10;
    }

    public static void main(String[] args) {
        AdvancedMath obj = new AdvancedMath();
        System.out.println(obj.add(5, 10));  // 25
        System.out.println(obj.add(5.5, 4.5));  // 10.0
    }

}

class addition{
	int add(int a,int b) {
		return a+b;
	}
	String add(String s,String p) {
		return s+p;
	}
}
class maths extends addition{
	public static void main(String[] args) {
		maths m=new maths();
		System.out.println(m.add(10, 2));
		System.out.println(m.add(10, 2));
	}
}
