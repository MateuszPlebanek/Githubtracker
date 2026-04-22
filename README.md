# Githubtracker

Githubtracker is a Java web application built to practice **CDI (Contexts and Dependency Injection)**, **JSF**, **Facelets**, and layered architecture based on **DAO**, **Service**, and **Controller**.

The application displays a list of GitHub users called *Githubers*, allows adding a new GitHub user, and removing a user from the list with **Ajax**.

It was developed as part of a Java training exercise to understand dependency injection, bean lifecycle, JSF pages, Facelets templating, and deployment on a **Full EE server**.

---

## Features

- Display a list of Githubers
- Track a new GitHub user
- Remove a Githuber from the list with `f:ajax`
- Use a `DAO` layer to encapsulate data access
- Use a `Service` layer for business logic
- Use CDI with `@Inject`, `@Dependent`, `@ApplicationScoped`
- Render data through **JSF pages**
- Use **Facelets templating**
- Deploy the application on **WildFly**

---

## Project Structure

The project is organized into several layers:

- **DAO layer**  
  Handles data access and stores Githubers in memory

- **Service layer**  
  Contains business logic and interacts with the DAO

- **Controller layer**  
  Contains JSF managed beans such as `GithubersController` and `TrackController`

- **View layer**  
  JSF pages built with Facelets:
  - `githubers.xhtml`
  - `track.xhtml`
  - `template.xhtml`

---

## Technologies Used

- Java 11
- Maven
- Jakarta CDI
- Jakarta Servlet
- Jakarta Faces (JSF)
- Facelets
- JSP / JSTL
- WildFly 39
- Eclipse

---

## Main Concepts Practiced

This project was built to practice:

- Dependency Injection
- CDI bean lifecycle
- Separation of concerns
- DAO pattern
- Service layer architecture
- JSF Expression Language (`#{...}`)
- Facelets templating
- Ajax with `f:ajax`
- WAR packaging and deployment on an application server

---

## How It Works

1. The client opens `/Githubtracker/faces/githubers.jsf`
2. `GithubersController` provides the list of Githubers
3. `GithubersService` interacts with `MemoryGithuberDAO`
4. JSF renders the page `githubers.xhtml`
5. The user can open `track.jsf` to add a new Githuber
6. `TrackController` handles the form submission
7. The user can remove a Githuber with the **Untrack** button
8. `f:ajax` refreshes only the Githubers list without reloading the whole page

---

## CDI Configuration

The project uses CDI annotations such as:

- `@Inject`
- `@Dependent`
- `@ApplicationScoped`
- `@Named`

A `beans.xml` file is present in:

```text
src/main/webapp/WEB-INF/beans.xml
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
