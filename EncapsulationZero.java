public class EncapsulationZero {
	public static void main(String[] args) {

		Thing thing = new Thing();
		thing.setDescription("Using getter() to print setter()");
		System.out.println(thing.getDescription());

		System.out.print("Encapsulation: ");
		System.out.println("Combining data and functionality into a single entity.");
		System.out.println("Control access to data.");
		System.out.println("Private Data is accessed with public methods.");
		System.out.println("The methods communicate private data.");

	}
}



class Thing {

	private String description;

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}