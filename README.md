## Tests

To test the CLI project, first make sure you are inside the `sprint-cli` folder.  
This folder contains the `pom.xml` file for the CLI application.  
If you are in the main project folder, run `cd sprint-cli` before running Maven commands.  

Before running the CLI, the API server should be started first.  
The CLI connects to the API through HTTP.  
By default, it expects the API to be running on `http://localhost:8080`.  
If the API is not running, the CLI will not be able to get the data.  

To run the automated tests, use:

`mvn test`

This command starts the Maven test process.  
Maven checks the project, compiles the code, and runs the JUnit tests.  
The CLI project includes a JUnit test for the question service.  
This test uses mocking, so it does not need the real API server to be running.  
Mocking is useful because it lets the test check the CLI logic without depending on the network or database.  

When the test runs successfully, Maven shows `BUILD SUCCESS`.  
It also shows how many tests were run, failed, or skipped.  
For this project, the expected result is that the tests run with zero failures and zero errors.  

The CLI can also be run manually after the API is started.  
To run the CLI manually, use:

`mvn compile exec:java -Dexec.mainClass=com.sprint.cli.Main`

This command compiles the CLI code and starts the `Main` class.  
The `Main` class sends four GET requests to the API.  
Each request answers one of the sprint questions.  
The CLI prints the results directly in the terminal.  

The CLI asks which airports are in each city.  
It also asks which aircraft each passenger has flown on.  
It asks which airports each aircraft uses.  
Finally, it asks which airports passengers have used.  

This project is split into two parts: the API and the CLI.  
The API stores the data and exposes the REST endpoints.  
The CLI is a separate client that reads the data from the API.  
This separation shows how two Java programs can communicate over HTTP.  

If the CLI cannot connect, the first thing to check is whether the API is running.  
The second thing to check is whether the API is running on port `8080`.  
The third thing to check is whether the correct folder is being used in the terminal.  
Maven commands must be run from the folder that contains the correct `pom.xml` file.  

In this project, `mvn test` is used to confirm that the CLI test works correctly.  
The manual CLI run confirms that the client can connect to the live API.  
Together, these checks show that the CLI project is ready to submit.