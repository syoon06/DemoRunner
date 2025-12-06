// This is the test class for Algorithm. These are just generic test cases. They do not encompass
// all the possible edge cases.

// By: SungJu Yoon

package com.example.demo;

public class AlgorithmTest {
    // Again, we are using print statements because I do not how to import JUnit on another IDE.

    /**
     * This is the default constructor.
     */
    public AlgorithmTest() {
        // nothing goes here because this is a default constructor.
    }

    /**
     * This is an example test case of when you try to retrieve an existing academic building.
     *
     * @return true/false depending on success.
     */
    public boolean testGetBuilding() {
        Algorithm testAlgo = new Algorithm(true, true);

        return testAlgo.getBuilding("McComas Hall").getBuildingName().equals("McComas Hall");
    }

    /**
     * This is another test case for the getBuilding() method when you try to retrieve information about
     * a non-existing building.
     *
     * @return true/false depending on success.
     */
    public boolean testGetBuildingNull() {
        Algorithm testAlgo = new Algorithm(true, true);

        return testAlgo.getBuilding("Whatever") == null;
    }

    /**
     * This tests the main algorithm for building that are not on the same side of the main campus from each
     * other. For this one, let's say McComas Hall and Torgerson Hall. Let's also say we want to be mindful of
     * weather + traffic issues.
     *
     * @return true/false depending on the success.
     */
    public boolean testAlgorithmOppositeCampusSides() {
        Algorithm testAlgo = new Algorithm(true, true);

        String output = testAlgo.mainAlgorithm("McComas Hall", "Torgerson Hall");

        return output.contains("are on the opposite sides of the main campus");
    }

    /**
     * This tests the main algorithm for building that are both on the same sides of the main campus but are
     * still on opposite ends of each other (diagonal). Same conditions as the previous test, but we are going
     * to use McBryde Hall and New Classroom Building.
     *
     * @return true/false depending on the success.
     */
    public boolean testAlgorithmDiagonalDistance() {
        Algorithm testAlgo = new Algorithm(true, true);

        String output = testAlgo.mainAlgorithm("McBryde Hall", "New Classroom Building");

        return output.contains("(walking distance-wise)");
    }

    /**
     * This tests the main algorithm, again under the same conditions, but in the case where the distance is
     * do-able but inclement weather or traffic congestions can complicate it. For this one, we are going to try
     * Durham Hall to Holden Hall.
     *
     * @return true/false depending on the success.
     */
    public boolean testAlgorithmInclementTraffic() {
        Algorithm testAlgo = new Algorithm(true, true);

        String output = testAlgo.mainAlgorithm("Holden Hall", "Durham Hall");

        return output.contains("please beware of possible congestions");

    }

    /**
     * This tests the main algorithm under the same conditions, and the commute is reasonable. We are going
     * to use McBryde Hall to Kelly Hall.
     *
     * @return true/false depending on the success.
     */
    public boolean testAlgorithmSuccess() {
        Algorithm testAlgo = new Algorithm(true, true);

        String output = testAlgo.mainAlgorithm("Kelly Hall", "McBryde Hall");

        return output.contains("You may try another schedule if you wish.");
    }

    /**
     * This just tests a case where an academic building does not exist.
     *
     * @return true/false depending on the success.
     */
    public boolean testAlgorithmFail() {
        Algorithm testAlgo = new Algorithm(true, true);

        String output = testAlgo.mainAlgorithm("Nonexistent Hall", "McBryde Hall");

        return output.contains("At least one of the buildings entered does not exist.");

    }

    /**
     * This method calls of the test cases.
     */
    public void runTestCases() {
        System.out.println("Testing getBuilding(), for a valid entry. Success?: ");
        System.out.println(this.testGetBuilding());

        System.out.println("Testing getBuilding(), for an invalid entry. Equals null?: ");
        System.out.println(this.testGetBuildingNull());

        System.out.println("Testing whether buildings are on opposite sides of main campus. Does it detect?: ");
        System.out.println(this.testAlgorithmOppositeCampusSides());

        System.out.println("Testing whether buildings are diagonally apart from each other. Does it detect?: ");
        System.out.println(this.testAlgorithmDiagonalDistance());

        System.out.println("Testing whether buildings are subject to delays from traffic/inclement weather. " +
                "Does it detect?: ");
        System.out.println(this.testAlgorithmInclementTraffic());

        System.out.println("Testing whether buildings are within reasonable range. Does it detect?: ");
        System.out.println(this.testAlgorithmSuccess());

        System.out.println("Testing if any entered buildings are invalid. Does it detect?: ");
        System.out.println(this.testAlgorithmFail());

    }

    /**
     * This prints the results of the test cases.
     *
     * @param args The default argument.
     */
    public static void main(String[] args) {
        AlgorithmTest runCases = new AlgorithmTest();
        runCases.runTestCases();

    }


}
