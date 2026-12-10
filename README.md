# java-servlet-project
Java servlet class project using Apache Tomcat.

# Java Servlet Project

## Project Description
This project demonstrates how a Java servlet works using Apache Tomcat. The application displays a Hello World message and dynamically generates the current date and time whenever the webpage is refreshed.

## Class Project Proposal
The objective of my project was to successfully set up and run a Java servlet.

I accomplished this by implementing:
- Apache Tomcat server configuration
- HTTP GET request handling
- Servlet URL mapping
- Server-side HTML generation
- Dynamic date and time display

## Technologies Used
- Java
- Apache Tomcat
- Visual Studio Code
- HTML
- PowerShell

## Installation Instructions
1. Install the Java JDK.
2. Install Apache Tomcat 10.1.
3. Configure the JAVA_HOME environment variable.
4. Open PowerShell in the folder containing HelloServlet.java.
5. Run the following commands, assuming Tomcat is installed in C:\tomcat:

```powershell
mkdir C:\tomcat\webapps\demo\WEB-INF\classes -Force

javac -cp "C:\tomcat\lib\servlet-api.jar" -d "C:\tomcat\webapps\demo\WEB-INF\classes" HelloServlet.java

cd C:\tomcat\bin
.\catalina.bat run
```

## Help and User Instructions
Open your browser and visit:
http://localhost:8080/demo/hello

Refresh the webpage to display the updated server date and time. Tomcat must remain running for the application to work.

## Deployment
The application is currently deployed locally using Apache Tomcat.

## Future Improvements
- Implement POST requests
- Accept user input through HTML forms
- Integrate a database
- Deploy the application publicly
