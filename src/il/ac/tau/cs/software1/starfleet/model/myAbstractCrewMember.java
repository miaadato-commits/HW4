package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {

	private final String name;
	private final int age;
	private final int yearsInService;

	public myAbstractCrewMember(String name, int age, int yearsInService) {
		this.name = name;
		this.age = age;
		this.yearsInService = yearsInService;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public int getYearsInService() {
		return yearsInService;
	}

	// Two crew members of any kind are equal if and only if they have the same name
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof CrewMember)) {
			return false;
		}
		CrewMember other = (CrewMember) obj;
		return name.equals(other.getName());
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}
}
