package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {

	private final List<Weapon> weapons;

	public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}

	// The built-in fire power, plus the fire powers of the weapons
	@Override
	public int getFirePower() {
		int firePower = super.getFirePower();
		for (Weapon weapon : weapons) {
			firePower += weapon.getFirePower();
		}
		return firePower;
	}

	// The total annual maintenance cost of the weapons, before any discount
	protected int getWeaponsCost() {
		int cost = 0;
		for (Weapon weapon : weapons) {
			cost += weapon.getAnnualMaintenanceCost();
		}
		return cost;
	}

	// The annual cost of the engines, rounded down. The multiplication is done in float
	protected int getEnginesCost(int costPerSpeedUnit) {
		return (int) (costPerSpeedUnit * getMaximalSpeed());
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tWeaponArray=" + weapons;
	}
}
