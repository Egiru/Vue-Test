🧹 House Keeping Record System
Author: Elvis Lau
Tech Stack: Spring Boot, MySQL, Vue.js, HTML, CSS, JavaScript

Overview:
This project is a Housekeeping Record System built as part of a technical assessment.
It includes:

- Spring Boot REST API
- Full CRUD (Create, Read, Update, Delete)
- Search (name / student ID)
- Pagination (backend-driven)
- Vue.js frontend with live API integration
- Add / Edit / Delete modals
- Responsive table UI

Features:
- REST API with JSON response format
- JPA + MySQL database
- Pagination with Pageable
- Input validation
- Error handling
- Auto timestamps (createdAt, updatedAt)

Frontend (Vue.js):
- Fetch student list from backend
- View students with pagination
- Add new student
- Edit existing student
- Delete student (with confirmation popup)
- Search by name / student ID
- Modern, clean UI

How to Run (Backend):
Import project:
- cd backend

Create database:
- CREATE DATABASE house_keeping;

Update application.properties:
- spring.datasource.url=jdbc:mysql://localhost:3306/house_keeping
- spring.datasource.username=root
- spring.datasource.password=
- spring.jpa.hibernate.ddl-auto=update
- spring.jpa.show-sql=true

Start the spring-boot:
- make sure to cd into demo first before running the spring boot using "cd demo"
- mvn spring-boot:run

List of 5 students in 1 page:
- GET /students?pageNo=1&pageSize=5 

Create student:
- POST /students

Update student:
- PUT /students/{id}

Delete student:
- DELETE /students/{id}

Search student via name or studentId:
- GET /students/search?name=John
OR
- GET /students/search?studentId=1234

How to run(frontend)

open 
- frontend/index.html
Uses Vue 3 via CDN — no build step needed.

This project was created within the given assignment timeframe and demonstrates:
- full-stack development skills
- clean API design
- real-time Vue.js integration
- UI/UX attention
- pagination + search logic
- MySQL schema + JPA management
