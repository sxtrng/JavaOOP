interface InterfaceZero {
	void showStuff();
}

class ClassZero implements InterfaceZero {

	ClassZero() {}

	@Override
	public void showStuff() {
		System.out.println("***************************************************");
		System.out.print("ClassZero ");
		System.out.println("Implements InterfaceZero.");
		System.out.print("The interface defines the classes methods. ");
		System.out.println("The implementing class must implement all interface methods.");
	}
}

public class InterfaceExampleZero { 
	public static void main(String[] args) {

		ClassZero cz = new ClassZero();

		cz.showStuff();
		
	}
}