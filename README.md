# Person-Aadhaar Spring Boot Application

## 📌 Project Description
This is a Spring Boot REST API project that demonstrates One-to-One mapping between Person and Aadhaar entities using Spring Data JPA and MySQL. The application supports full CRUD operations for both entities.

## 🚀 Technologies Used
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## 📂 Project Structure
- Entity Layer: Person, Aadhaar
- Repository Layer: PersonRepo, AadhaarRepo
- Controller Layer: PersonController, AadhaarController

## 🧩 Entity Relationship
- One Person has One Aadhaar
- One Aadhaar belongs to One Person
- Mapping implemented using @OneToOne annotation

## 🛠️ CRUD Operations
### Aadhaar
- Create Aadhaar
- Get Aadhaar by ID
- Get All Aadhaar
- Update Aadhaar
- Delete Aadhaar

### Person
- Create Person using Aadhaar ID
- Get Person by ID
- Get All Persons
- Update Person
- Delete Person

## 🔗 Sample API Endpoints
- POST `/person/{aadhaarId}`
- GET `/person/{id}`
- GET `/person`
- PUT `/person/{id}`
- DELETE `/person/{id}`

## 🗄️ Database Configuration
Configured using MySQL in `application.properties`.

## ✅ How to Run
1. Clone the repository
2. Configure MySQL credentials in `application.properties`
3. Run the Spring Boot application
4. Test APIs using Postman


