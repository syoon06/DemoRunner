package com.example.demo;

public class AcademicBuildingTest {

    // I don't know how to import student.TestCase into IntelliJ, so test cases are going to be
    // a bunch of print statements.
    public AcademicBuildingTest() {
        // Using default constructor.
    }


    /**
     * This is the test case to check that the campus building name (getter method) works as intended.
     * This is the under the assumption that they put in a valid building name.
     *
     * @return true/false depending on whether it was successful or not.
     */
    public boolean testGetIsOnCampus() {
        AcademicBuilding testBuilding = new AcademicBuilding(true, 4, "Holden Hall",
                true, false);

        return testBuilding.getBuildingName().equals("Holden Hall");
    }

    /**
     * This tests the getter method for the main quadrant value for an academic building. In this case,
     * we will be testing with a building that is not on the main side of main-campus.
     *
     * @return true/false depending on whether it was successful or not.
     */
    public boolean testGetMainQuadrantFalse() {
        AcademicBuilding testBuilding = new AcademicBuilding(false, 4, "Holden Hall",
                true, false);

        return testBuilding.getMainQuadrant() == -1;

    }

    /**
     * This tests the getter method for the main quadrant value for an academic building. In this case,
     * we will be testing with a building that is on the main side of main-campus.
     *
     * @return true/false depending on whether it was successful or not.
     */
    public boolean testGetMainQuadrantTrue() {
        AcademicBuilding testBuilding = new AcademicBuilding(true, 4, "Holden Hall",
                true, false);

        return testBuilding.getMainQuadrant() == 4;
    }

    /**
     * This tests whether the academic building's name is correctly returned.
     *
     * @return true/false depending on whether it was successful or not.
     */
    public boolean testGetBuildingName() {
        AcademicBuilding testBuilding = new AcademicBuilding(true, 4, "Holden Hall",
                true, false);

        return testBuilding.getBuildingName().equals("Holden Hall");


    }

    /**
     * This tests if a building is near traffic or not.
     *
     * @return true/false depending on whether it was successful or not.
     */
    public boolean testGetNearTraffic() {
        AcademicBuilding testBuilding = new AcademicBuilding(true, 4, "Holden Hall",
                true, false);

        return testBuilding.getNearTraffic();
    }

    /**
     * This tests if a building is located near an incline/decline.
     *
     * @return true/false depending on whether it is or not.
     */
    public boolean testGetNearIncline() {
        AcademicBuilding testBuilding = new AcademicBuilding(true, 4, "Holden Hall",
                true, false);

        return testBuilding.getNearIncline();
    }


    /**
     * These are running the test cases. It is at the users' discretion to determine if these answers are
     * correct or not.
     *
     */
    public void runTestsCases() {
        System.out.println("The expected value is 'Holden Hall'. The resulting answer is: ");
        System.out.println(this.testGetBuildingName());

        System.out.println("The expected value is true. The resulting answer is: ");
        System.out.println(this.testGetIsOnCampus());

        System.out.println("The expected value is false. The resulting answer is: ");
        System.out.println(this.testGetNearIncline());

        System.out.println("The expected value is true. The resulting answer is: ");
        System.out.println(this.testGetNearTraffic());

        System.out.println("The expected value is -1. The resulting answer is: ");
        System.out.println(this.testGetMainQuadrantFalse());

        System.out.println("The expected value is 4. The resulting answer is: ");
        System.out.println(this.testGetMainQuadrantTrue());

        // End of test cases:

    }

    /**
     * Running the test cases.
     *
     * @param args The default constructor.
     */
    public static void main(String[] args) {
        AcademicBuildingTest runCases = new AcademicBuildingTest();
        runCases.runTestsCases();
    }

}


