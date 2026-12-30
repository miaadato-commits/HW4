package il.ac.tau.cs.software1.starfleet.model;
public class Officer extends CrewWoman {

	private final OfficerRank rank;

	public Officer(String name, int age, int yearsInService, OfficerRank rank) {
		super(age, yearsInService, name);
		this.rank = rank;
	}

	// The rank of the officer
	public OfficerRank getRank() {
		return rank;
	}
}
