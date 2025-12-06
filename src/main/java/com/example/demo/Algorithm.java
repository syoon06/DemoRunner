package com.example.demo;

import java.util.ArrayList;

public class Algorithm {
    // Fields:
    private ArrayList<AcademicBuilding> academicBuildings;
    private boolean weatherOption;
    private boolean trafficOption;

    // Constructors:
    public Algorithm(boolean weather, boolean traffic) {
        this.weatherOption = weather;
        this.trafficOption = traffic;

        this.academicBuildings = new ArrayList<AcademicBuilding>();

        // Basic error handling.
        if (!weather && !traffic) {
            throw new IllegalArgumentException("You must select at least ONE option.");
        }

        // Initializing campus building list:
        academicBuildings.add(new AcademicBuilding(true, 1, "Surge Space Building",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 1, "Goodwin Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 1, "Durham Hall",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 1, "Whitmore Hall",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 2,
                "Data & Decision Science Building", false, false));
        academicBuildings.add(new AcademicBuilding(true, 2,
                "New Classroom Building", false, false));
        academicBuildings.add(new AcademicBuilding(true, 2,
                "Undergraduate Research Building", false, false));
        academicBuildings.add(new AcademicBuilding(true, 2, "Hitt Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 3,
                "Johnston Student Center", true, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Cowgill Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Burchard Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Hahn Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 3, "Pamplin Hall",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Derring Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Robeson Hall",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Williams Hall",
                true, false));
        academicBuildings.add(new AcademicBuilding(true, 3, "Bishop-Favrao Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 3, "Burruss Hall",
                true, false));
        academicBuildings.add(new AcademicBuilding(true, 3, "Davidson Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 4, "Lavery Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 4, "McBryde Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 4, "Holden Hall",
                true, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Norris Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Kelly Hall",
                false, true));
        academicBuildings.add(new AcademicBuilding(true, 4, "Patton Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Hancock Hall",
                true, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Torgerson Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(true, 4, "Major Williams Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Shanks Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Lane Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "CLMS Building",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Torgerson Hall",
                true, true));
        academicBuildings.add(new AcademicBuilding(false, 5, "Hillcrest Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(true, 4, "Squires Student Center",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Moss Arts Center",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Hutcheson Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Sandy Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Litton-Reaves Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Price Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Graduate Life Center",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Saunders Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Agnew Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Latham Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Seitz Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Cheatham Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Seitz Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Wallace Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Smith Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "Engel Hall",
                false, false));
        academicBuildings.add(new AcademicBuilding(false, 5, "McComas Hall",
                true, true));
    }

    /**
     * Finding the associated building.
     *
     * @return The building (or it will throw an illegal argument exception).
     */
    public AcademicBuilding getBuilding(String name){
        for (int i = 0; i < academicBuildings.size(); i++) {
            if (academicBuildings.get(i) != null && academicBuildings.get(i).getBuildingName().equals(name)) {
                return academicBuildings.get(i);
            }
        }
        return null;
    }

    public String mainAlgorithm(String firstBuildingName, String secondBuildingName) {
        AcademicBuilding buildingA = this.getBuilding(firstBuildingName);
        AcademicBuilding buildingB = this.getBuilding(secondBuildingName);

        if (buildingA == null || buildingB == null) {
            return "At least one of the buildings entered does not exist. Check spelling and ensure it is an " +
                    "ACADEMIC BUILDING.";
        }

        if (buildingA.getIsOnCampus() != buildingB.getIsOnCampus()) {
            return buildingA.getBuildingName() + " and " + buildingB.getBuildingName() +
                    " are on the opposite sides of the main campus. Try a different section!";
        }
        if (Math.abs((buildingA.getMainQuadrant() - buildingB.getMainQuadrant())) == 2) {
            return buildingA.getBuildingName() + " and " + buildingB.getBuildingName() +
                    " are too far from each other (walking distance-wise). Try a different section!";
        }
        if (buildingA.getMainQuadrant() != buildingB.getMainQuadrant() && ((buildingA.getNearIncline() ||
                buildingB.getNearIncline()) || (buildingA.getNearTraffic() || buildingB.getNearTraffic()))) {
            return "The distance between " + buildingA.getBuildingName() + " and " + buildingB.getBuildingName() +
                    " is manageable, but please beware of possible congestions due to traffic or on the occasions of " +
                    "inclement weather.";
        }
        return "The commute between " + buildingA.getBuildingName() + " and " + buildingB.getBuildingName() +
                " looks good. You may try another schedule if you wish.";
    }




}
