# Gather & Graze — Java 25 WAR

Plain Java web application using Jakarta Servlet 6.1 and JSP. **No Spring Boot or Spring Framework.**

## Requirements
- JDK 25 (both `java`, `javac`, and Maven must use Java 25)
- Maven 3.9+
- Apache Tomcat 11 for deployment

## Features
- Sample recipe catalogue
- Search by title, category or description
- Recipe details with ingredients and method
- Add and delete recipes
- Responsive styling

## Build
```bash
java -version
javac -version
mvn -version
mvn clean package
```
The WAR is created at `target/gather-graze.war`.

## Deploy
Copy the WAR to Tomcat 11's `webapps/` directory and start Tomcat. Open:
`http://YOUR_SERVER_IP:8080/gather-graze/`

Tomcat 11 is required because the app uses Jakarta Servlet 6.1 (`jakarta.*`). Tomcat 9 and earlier use the older `javax.*` namespace.

## Data storage note
This starter uses in-memory sample data. New recipes and deletions are not retained after the application restarts. A database can be added as a next step for persistent storage.
