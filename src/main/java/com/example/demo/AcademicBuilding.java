// This is the class that defines an Academic Building.

// By: SungJu Yoon

package com.example.demo;

public class AcademicBuilding {
    // Fields:
    private boolean isOnMainCampus;
    private int mainQuadrant;
    private String buildingName;
    private boolean nearTrafficRoute;
    private boolean nearIncline;

    // Constructors:

    /**
     * This is the constructor that initializes an academic building.
     * @param inputOnCampus
     * @param inputQuadrant
     * @param inputName
     * @param inputNearTraffic
     * @param inputNearIncline
     */
    public AcademicBuilding(boolean inputOnCampus, int inputQuadrant, String inputName, boolean inputNearTraffic,
                            boolean inputNearIncline) {
        this.isOnMainCampus = inputOnCampus;
        this.mainQuadrant = inputQuadrant;
        this.buildingName = inputName;
        this.nearTrafficRoute = inputNearTraffic;
        this.nearIncline = inputNearIncline;
    }

    // Public Methods:
    /**
     * Getter method for whether this building is on main-campus or not.
     *
     * @return whether it is on main campus or not.
     */
    public boolean getIsOnCampus() {
        return this.isOnMainCampus;
    }

    /**
     * Getter method for which quadrant, of main-campus, this building lies.
     *
     * @return -1/(value 1-4) depending on which building it is called on.
     */
    public int getMainQuadrant() {
        if (!this.isOnMainCampus) {
            return -1;
        }
        return this.mainQuadrant;
    }

    /**
     * Getter method for the name of the building.
     *
     * @return The building's name.
     */
    public String getBuildingName() {

        return this.buildingName;
    }

    /**
     * Getter method for whether this building is near a traffic route or not.
     *
     * @return true/false depending on whether this condition is true or not.
     */
    public boolean getNearTraffic() {

        return this.nearTrafficRoute;
    }

    /**
     * Checks if the building lies near an incline or not (stairs count).
     *
     * @return true/false, depending on the condition.
     */
    public boolean getNearIncline() {

        return this.nearIncline;
    }
}
