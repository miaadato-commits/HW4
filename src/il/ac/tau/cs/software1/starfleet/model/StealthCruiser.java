package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 */
public class StealthCruiser extends Fighter {

	private static final int COST_PER_CLOAKING_DEVICE = 50;

	private static final String STANDARD_WEAPON_NAME = "Laser Cannons";
	private static final int STANDARD_WEAPON_FIRE_POWER = 10;
	private static final int STANDARD_WEAPON_COST = 100;

	// The number of stealth cruisers that were created so far, in the whole program
	private static int numberOfCloakingDevices = 0;

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		numberOfCloakingDevices++;
	}

	// Creates a stealth cruiser with the standard weapons.
	// The other constructor counts the ship, so it is not counted again here
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, standardWeapons());
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return super.getAnnualMaintenanceCost() + COST_PER_CLOAKING_DEVICE * numberOfCloakingDevices;
	}

	private static List<Weapon> standardWeapons() {
		List<Weapon> weapons = new ArrayList<>();
		weapons.add(new Weapon(STANDARD_WEAPON_NAME, STANDARD_WEAPON_FIRE_POWER, STANDARD_WEAPON_COST));
		return weapons;
	}
}
