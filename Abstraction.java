package kse_package;

abstract class cars{
	public abstract void  fueltype();
	
	public void color()
	{
		System.out.println("black");
	}
}

class tata extends cars{

	@Override
	public void fueltype() {
		System.out.println("cng");	
	}
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		tata a = new tata();
		a.fueltype();
		a.color();
	}

}

