# JSONPlaceholder API Automation (Cucumber + Rest Assured)

This repository contains a small API automation project built using Cucumber (BDD) and Rest Assured.

I created this project mainly to practice API automation basics and API chaining, where the output of one API is used as input for the next API.

---

## Tools & Technologies Used

- Java  
- Rest Assured  
- Cucumber  
- Maven  
- JUnit  

---

## APIs Covered

The following JSONPlaceholder APIs are tested in this project:

- POST `/posts` – create a post  
- GET `/posts/{id}` – fetch a post  
- PATCH `/posts/{id}` – update a post  
- DELETE `/posts/{id}` – delete a post  

---

## Test Flow (API Chaining)

The test follows this flow:

1. A post is created using the POST API  
2. The `id` from the POST response is extracted  
3. The same `id` is then used for:
   - GET request
   - PATCH request
   - DELETE request  

---

## Important Note About JSONPlaceholder

JSONPlaceholder is a mock API, so it does not store data permanently.

Because of this:
- GET after POST returns 404
- PUT `/posts/{id}` is unstable and may return 500
- PATCH works more reliably, so PATCH is used instead of PUT
- Update and delete responses may return default or empty values

Assertions in this project are written keeping these limitations in mind.

---

## Validations Done

- Status code validation for each API  
- Validation that `id` is present in POST response  
- Successful execution of chained API calls  

No unnecessary validations are added.

---

## How to Run the Tests

1. Clone this repository  
2. Import it as a Maven project in Eclipse or IntelliJ  
3. Run the tests using the command below:

```bash
mvn test
