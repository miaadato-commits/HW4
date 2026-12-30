package il.ac.tau.cs.software1.starfleet.model;

public class Cylon extends myAbstractCrewMember {

	private final int modelNumber;

	public Cylon(String name, int age, int yearsInService, int modelNumber) {
		super(name, age, yearsInService);
		this.modelNumber = modelNumber;
	}

	// The number of the model that this Cylon was built from (between 1 and 12)
	public int getModelNumber() {
		return modelNumber;
	}
}
