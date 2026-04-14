# Task Manager
 
A simple to-do list web application built with Spring Boot — one of my first projects with the framework.
 
## Tech Stack
 
- **Spring Boot** with Spring Web and Thymeleaf
- **MVC architecture** — controllers use `@GetMapping` and `@PostMapping`
- **Lombok** `@Data` for cleaner model code
 
## Features
 
- Add new tasks
- Mark tasks as complete / incomplete (toggleable)
- Remove tasks
 
## Limitations
 
Task data is stored in an in-memory `List`, so everything resets on restart. A proper database is the next planned step — this project was intentionally kept simple to focus on learning Spring Boot fundamentals first.
 
## Running the Project

Run the project on your local IDE, then open `http://localhost:8080` in your browser.
