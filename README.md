# Githubtracker

Githubtracker is a Java web application built to pratice **CDI (Contexts and Dependency Injection)** with layered architecture based on **DAO**, **Service**, and **Servlet**.

The application displays a list of GitHub users called *Githubers* on JSP page.
It was developed as part of a Java training exercice to understand dependency injection, bean lifecycle, and deployment on a **Full EE server**.

---

## Features

- Display a list of Githubers
- Use a `DAO`layer to encapsulate data access
- Use a `Service` layer for business logic
- Use CDI with `@Inject` and `@Dependent`
- Render data through a Servlet and a JSP page
- Deploy the application on **WildFly**

---

## Project Structure

The project is organized into several layers:

- **DAO layer**
  Handles data access and provides the list of Githubers
  
- **Service layer**
  Contains business logic and interacts with the DAO
  
- **Controller layer**
  Contains the Servlet that handles HTTP requests and forwards data to the JSP
  
- **View layer**
  JSP page that displays the Githubers list
  
---

## Technologies Used

- Java 11
- Maven
- Jakarta CDI
- Jakarta Servlet
- JSP 
- JSTL
- WildFly 39
- Eclpise

---

## Main Concepts Practiced

This project was built to practice:

- Dependency Injection
- CDI bean lifecycle
- Separation of concerns
- DAO pattern
- Service layer architecture
- WAR packaging and deployment on an application server

---

## How It Works

1. The client sends a request to `/Githubtracker/githubers`
2. `GithubersServlet` handles the request
3. The servlet uses `GithubersService`
4. `GithubersService` receives its dependency through CDI injection
5. The service calls `GithuberDAO`
6. `DumbGithuberDAO` returns a static list of Githubers
7. The servlet forwards the data to `githubers.jsp`
8. The JSP displays the list in the browser

---

## CDI configuration

The project uses CDI annotations such as:

- `@Inject`
- `@Dependent`

A `beans.xml` file is present in:

```text
src/main/WEB-INF/beans.xml
```

---

## Run the Project

### Prerequisites

Before running the projet, make sure you have:

- Java 11 or higher
- Maven
- WildFly installed

### Deploy 

Deploy the generated War file on WildFly, start the server, and open the application in your browser:
`http://localhost:8080/Githubtracker/githuber
