package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 */
public class Fighter extends myAbstractBattleship {

	private static final int BASE_COST = 2500;
	private static final int ENGINES_COST_PER_SPEED_UNIT = 1000;

	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsCost() + getEnginesCost(ENGINES_COST_PER_SPEED_UNIT);
	}
}
