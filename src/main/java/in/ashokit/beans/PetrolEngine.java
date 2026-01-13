package in.ashokit.beans;

public class PetrolEngine implements IEngine{
	public PetrolEngine() {
		System.out.println("PetrolEngine :: constructor");
	}

	public int start() {
		System.out.println("petrol Engine Started...");
		return 1;
	}
}
