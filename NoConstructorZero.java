public class NoConstructorZero {
	public static void main(String[] args) {
		
		Thing thing = new Thing();
		System.out.println(thing);

		System.out.println("Although no constructor was written,");
		System.out.print("one is implicitly running behind the scenes.");

	}
}

class Thing {

}