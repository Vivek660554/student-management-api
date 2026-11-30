# Student Management System REST API

Backend RESTful application implemented using **Spring Boot** and **MySQL** to manage students' data and course enrolment.[cite: 2, 4] It is an incremental project implemented in enterprise Java lab modules and focuses on full-cycle API development including relational persistence, validation, security, and testing.[cite: 1, 2, 3, 4, 5, 6, 7]

### Main Features
- **CRUD Operations:** REST endpoints (`GET`, `POST`, `PUT`, `DELETE`) for CRUD operations on students and assign courses.[cite: 1, 4]
- **Relational Persistence:** Implemented using Spring Data JPA & Hibernate with bi-directional relationship `@OneToMany` / `@ManyToOne` on `Student` & `Course` entities.[cite: 2, 4]
- **Querying, Paginating & Sorting:** Derived query methods (by name, keywords, and emails) as well as `Pageable` and `Sort`.[cite: 3]
- **Validation & Exception Handling:** Request payload validation using Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Email`) and centralized error responses using `@RestControllerAdvice`. [cite: 5]
- **API Security:** Endpoint security through Spring Security with HTTP Basic authentication.[cite: 7]
- **Testing:** Manually tested using cURL and automated using JUnit 5 and `MockMvc`. [cite: 6]
