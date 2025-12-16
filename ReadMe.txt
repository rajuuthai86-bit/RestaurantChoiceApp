Name : Restaurant Choice Application

Description : A backend application that helps teams collectively decide on a restaurant for lunch through random selection.

Features:

Task 1: Web interface for users to submit restaurant choices via API
Task 2: Backend API returns random restaurant from submitted choices
Task 3: Multiple users can submit restaurant choices
Task 4: Request random choice; session locks after selection
Task 5: Multiple sessions with unique codes; invite guests to specific sessions
Task 6: Pre-defined authorized users who can initiate sessions
Stretch Goal 1: Only the first submitter can pick the random restaurant
Stretch Goal 2: Automated build and deployment scripts for any machine

Project Structure
 
 ├── backend/
│   └── src/
│       └── main/
│           ├── java/com/restaurant/app/
│           │   ├── RestrntChoiceApp.java
│           │   ├── config/
│           │   │   └── WebConfig.java
│           │   ├── controller/
│           │   │   ├── SessionController.java
│           │   │   └── UserController.java
│           │   ├── dto/
│           │   │   ├── PickRestaurantDTO.java
│           │   │   └── RestaurantDTO.java
│           │   │   ├── SessionDTO.java
│           │   │   └── SessionStateDTO.java
│           │   │   ├── UserDTO.java 
│           │   ├── exception/
│           │   │   └── RestrntExceptionHandler.java
│           │   ├── model/
│           │   │   └── Session.java
│           │   └── service/
│           │       ├── SessionService.java
│           │       └── UserService.java
│           └── resources/
│               └── application.properties

Build and Run

	bashcd backend
	mvn clean install
	mvn spring-boot:run

The backend will start on http://localhost:8080

API Endpoints

Session Management

Create Session (Authorized users only)

		httpPOST /api/sessions/create
		
		Content-Type: application/json
		
		{
		  "username": "Member1"
		}
		
		Response: Session object with sessionCode
	
Get Session
		httpGET /api/sessions/{sessionCode}
		
		Response: Session object with all details
		Add Restaurant
		httpPOST /api/sessions/{sessionCode}/restaurants
		Content-Type: application/json
		
		{
		  "name": "Pizza Palace"
		}
		
		Response: Updated session object
		
Pick Restaurant

		httpPOST /api/sessions/{sessionCode}/pick
		
		Response: Session object with selectedRestaurant

Get All Sessions

		httpGET /api/sessions
		
		Response: Map of all active sessions
		
User Management

	Get Authorized Users
	
		httpGET /api/users/authorized
		
		Response: List of authorized usernames
	
	Check User Authorization
	
	httpGET /api/users/check/{username}
	
	Response: { "username": "Member1", "authorized": true }

Pre-defined Authorized Users

	The following users can create sessions (case-insensitive):
		Member1
		Member2
		Member3
		Member4
		Member5
		Member6
		Member7
		Member8


