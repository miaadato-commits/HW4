package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {

	private static final int BUILT_IN_FIRE_POWER = 10;

	private final String name;
	private final int commissionYear;
	private final float maximalSpeed;
	private final Set<? extends CrewMember> crewMembers;

	public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getCommissionYear() {
		return commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		return maximalSpeed;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}

	@Override
	public int getFirePower() {
		return BUILT_IN_FIRE_POWER;
	}

	// Two ships are equal if and only if they have the same name
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Spaceship)) {
			return false;
		}
		Spaceship other = (Spaceship) obj;
		return name.equals(other.getName());
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	@Override
	public String toString() {
		return getClass().getSimpleName()
				+ "\n\tName=" + name
				+ "\n\tCommissionYear=" + commissionYear
				+ "\n\tMaximalSpeed=" + maximalSpeed
				+ "\n\tFirePower=" + getFirePower()
				+ "\n\tCrewMembers=" + crewMembers.size()
				+ "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
	}
}
