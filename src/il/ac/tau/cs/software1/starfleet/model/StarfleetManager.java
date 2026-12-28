package il.ac.tau.cs.software1.starfleet.model;


import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> ships = new ArrayList<>(fleet);
		ships.sort((first, second) -> {
			int comparison = Integer.compare(second.getFirePower(), first.getFirePower());
			if (comparison != 0) {
				return comparison;
			}

			comparison = Integer.compare(second.getCommissionYear(), first.getCommissionYear());
			if (comparison != 0) {
				return comparison;
			}

			return first.getName().compareTo(second.getName());
		});

		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : ships) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instanceCounts = new HashMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			Integer count = instanceCounts.get(className);
			instanceCounts.put(className, count == null ? 1 : count + 1);
		}
		return instanceCounts;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalCost = 0;
		for (Spaceship ship : fleet) {
			totalCost += ship.getAnnualMaintenanceCost();
		}
		return totalCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponNames = new HashSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myBattleship) {
				myBattleship battleship = (myBattleship) ship;
				for (Weapon weapon : battleship.getWeapon()) {
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestRankingOfficers = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer highestRankingOfficer = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officer = (Officer) crewMember;
					if (highestRankingOfficer == null
							|| officer.getRank().compareTo(highestRankingOfficer.getRank()) > 0) {
						highestRankingOfficer = officer;
					}
				}
			}
			if (highestRankingOfficer != null) {
				highestRankingOfficers.put(highestRankingOfficer, ship);
			}
		}
		return highestRankingOfficers;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> rankCounts = new EnumMap<>(OfficerRank.class);
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					OfficerRank rank = ((Officer) crewMember).getRank();
					Integer count = rankCounts.get(rank);
					rankCounts.put(rank, count == null ? 1 : count + 1);
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> ranks = new ArrayList<>();
		for (Map.Entry<OfficerRank, Integer> rankCount : rankCounts.entrySet()) {
			ranks.add(new AbstractMap.SimpleEntry<>(rankCount.getKey(), rankCount.getValue()));
		}
		ranks.sort((first, second) -> {
			int comparison = Integer.compare(first.getValue(), second.getValue());
			return comparison != 0 ? comparison : first.getKey().compareTo(second.getKey());
		});
		return ranks;
	}

}
