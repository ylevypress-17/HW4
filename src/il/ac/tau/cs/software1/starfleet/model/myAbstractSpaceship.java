package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {

	private final String name;
	private final int commissionYear;
	private final float maximalSpeed;
	private final Set<? extends CrewMember> crewMembers;

	protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public final String getName() {
		return name;
	}

	@Override
	public final int getCommissionYear() {
		return commissionYear;
	}

	@Override
	public final float getMaximalSpeed() {
		return maximalSpeed;
	}

	@Override
	public final Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}

	@Override
	public int getFirePower() {
		return 10;
	}

	@Override
	public final String toString() {
		return getClass().getSimpleName()
				+ "\n\tName=" + getName()
				+ "\n\tCommissionYear=" + getCommissionYear()
				+ "\n\tMaximalSpeed=" + getMaximalSpeed()
				+ "\n\tFirePower=" + getFirePower()
				+ "\n\tCrewMembers=" + getCrewMembers().size()
				+ "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost()
				+ getAdditionalPropertiesAsString();
	}

	@Override
	public final boolean equals(Object other) {
		return this == other || other instanceof myAbstractSpaceship
				&& Objects.equals(name, ((myAbstractSpaceship) other).name);
	}

	@Override
	public final int hashCode() {
		return Objects.hashCode(name);
	}

	protected String getAdditionalPropertiesAsString() {
		return "";
	}
}
