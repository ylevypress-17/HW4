package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {

	private final String name;
	private final int age;
	private final int yearsInService;

	protected myAbstractCrewMember(String name, int age, int yearsInService) {
		this.name = name;
		this.age = age;
		this.yearsInService = yearsInService;
	}

	@Override
	public final String getName() {
		return name;
	}

	@Override
	public final int getAge() {
		return age;
	}

	@Override
	public final int getYearsInService() {
		return yearsInService;
	}

	@Override
	public final boolean equals(Object other) {
		return this == other || other instanceof myAbstractCrewMember
				&& Objects.equals(name, ((myAbstractCrewMember) other).name);
	}

	@Override
	public final int hashCode() {
		return Objects.hashCode(name);
	}
}
