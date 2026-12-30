package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 */
public class Bomber extends myAbstractBattleship {

	private static final int BASE_COST = 5000;
	// Every technician lowers the cost of the weapons by one part out of ten (10%)
	private static final int DISCOUNT_PARTS = 10;

	private final int numberOfTechnicians;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsCost() * (DISCOUNT_PARTS - numberOfTechnicians) / DISCOUNT_PARTS;
	}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return numberOfTechnicians;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tNumberOfTechnicians=" + numberOfTechnicians;
	}
}
