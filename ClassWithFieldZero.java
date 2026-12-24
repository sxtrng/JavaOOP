public class ClassWithFieldZero {
	public static void main(String[] args) {

		Thing thing = new Thing();

		System.out.println(thing.description);
		
	}
}

class Thing {
	
	public String description = "This is a public field.";

	Thing() {}

}