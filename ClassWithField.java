public class ClassWithField {
	public static void main(String[] args) {

		Thing thing = new Thing("String in Constructor.");
		thing.printDescription();
		
	}
}

class Thing {
	
	private String description;

	Thing(String description) {
		this.description = description;
	}

	public void printDescription() {
		System.out.println(description);
	}
}