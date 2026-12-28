package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBattleship extends myAbstractSpaceship {

	private final List<Weapon> weapons;

	protected myBattleship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	@Override
	public int getFirePower() {
		int firePower = super.getFirePower();
		for (Weapon weapon : weapons) {
			firePower += weapon.getFirePower();
		}
		return firePower;
	}

	public List<Weapon> getWeapon() {
		return weapons;
	}

	protected final int getWeaponsAnnualMaintenanceCost() {
		int cost = 0;
		for (Weapon weapon : weapons) {
			cost += weapon.getAnnualMaintenanceCost();
		}
		return cost;
	}

	@Override
	protected String getAdditionalPropertiesAsString() {
		return super.getAdditionalPropertiesAsString() + "\n\tWeaponArray=" + getWeapon();
	}
}
