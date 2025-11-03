📋 Project Overview

This Java application consumes any public REST API, fetches the response dynamically, and displays it in a structured, formatted JSON view on a web interface.
The goal of this project is to demonstrate handling of HTTP requests, JSON parsing, and web-based visualization using Spring Boot.

🚀 Features

Accepts any valid REST API URL as input.

Sends HTTP GET requests using Java’s built-in HttpClient.

Parses and formats JSON responses using Jackson.

Displays data in a user-friendly, structured format on a web page.

Runs locally using an embedded Tomcat server (Spring Boot).

Handles errors gracefully (invalid URLs, non-JSON responses, etc.).

---------------------------------------------------------------------------------------

| Component        | Technology Used                          |

| **Language**     | Java 17+                                 |
| **Framework**    | Spring Boot 3.x                          |
| **HTTP Client**  | java.net.http.HttpClient                 |
| **JSON Parsing** | Jackson (com.fasterxml.jackson.databind) |
| **Frontend**     | HTML + Thymeleaf                         |
| **IDE**          | IntelliJ IDEA                            |

--------------------------------------------------------------------------------------

⚙️ Setup Instructions
1️⃣ Prerequisites
Ensure you have the following installed:
Java 17 or above
Maven 3.6+
IntelliJ IDEA (or any Java IDE)
---------------------------------------------------------------------------------------

3️⃣ Build and Run
Using IntelliJ:
Open the project folder in IntelliJ.
Wait for Maven to download dependencies.
Run ApiConsumerApplication.java (the Spring Boot main class).

---------------------------------------------------------------------------------------

🌍 Example APIs to Try
Here are a few open APIs you can use to test:
| API Name         | URL                                       |
| ---------------- | ----------------------------------------- |
| GitHub User API  | `https://api.github.com/users/octocat`    |
| Dog Facts        | `https://dog.ceo/api/breeds/image/random` |
| Cat Facts        | `https://catfact.ninja/fact`              |

---------------------------------------------------------------------------------------

👤 Author
Nishant Tiwari
nishant.tiwari2608@gmail.com
java Developer Organization: CODTECH Solutions