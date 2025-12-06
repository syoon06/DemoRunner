Virginia Tech Commute-Time Indicator for Course Registration
By: SungJu Yoon 

**Overview/Purpose: **
This project allows students to make more informed decisions when they are doing course selection. The course registration software accounts for tight commute times, which is fifteen minutes. However, that is not enough to say that the 
commute between one academic building to another is feasible. There has to be more considerations: are they on the same sides of the main campus? Do inclines exist near it? This can be a problem on the occasions of inclement weather.
Additionally, is the building located in an area that has a lot of passing students, traffic, etc. We need to effectively consider all of these things before we can say that fifteen minutes is viable. 
For this project, the program runs under the assumption that we want to account for: distance between the academic building, inclines that can have an impact during inclement weather, and traffic congestion. 


**Here is a link that provides a high-level overview of how this program works:** 
https://www.youtube.com/watch?v=MWSaCQkQjdY

**Installation and setup instructions: **   
- Each backend side of things are the java files. If you go into the src/main/java/com.example.demo/, you will find the files.
- The HTML file is located seperately, as a rule of Spring Boot framework, it exists within src/main/resources/static/.
- In order to run, you have to right-click "DemoApplication". It will take a few seconds to boot up. This is like the project runner.
- Afterwards, you would go into your browser and head over to http://localhost:8080/index.html. You would replace 8080 with the port number that is provided in the console, if it is not 8080.
- From there, you can experiment with different test cases.

**  Technologies/Libraries used: **
- Spring Boot was the framework that was used to bridge the front-end and the back-end together. It allows me to make a call to my java-based algorithm when a user input is provided on the HTML side.
- Java was used for the backend: defining classes, writing algorithms.
- HTML/JavaScript was used for frontend: developing the interface, interactable parts.

**  Main contributor: **
- SungJu Yoon 
