package il.ac.tau.cs.software1.starfleet.model;
public class CrewWoman extends myAbstractCrewMember {

	// Note the order of the parameters: the name is the last one
	public CrewWoman(int age, int yearsInService, String name){
		super(name, age, yearsInService);
	}
}
