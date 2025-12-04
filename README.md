# Golf Club Tournament & Membership API (Docker QAP)

This project is a Spring Boot REST API for managing golf club members and tournaments.  
It demonstrates:

- Object-relational mapping (ORM) with JPA/Hibernate
- Relationships between Members and Tournaments (Many-to-Many)
- Search APIs
- Docker support (app + MySQL)
- Step toward deployment using AWS RDS (and optionally EC2)

---

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL 8
- Docker / Docker Compose
- (Optional) AWS RDS for MySQL
- (Optional) AWS EC2 for deployment

---

## How to Run the Project

### 1. Run with Docker (recommended for marking)

Prereqs:

- Docker and Docker Compose installed

In the project root:

```bash
docker compose up --build

This will:
Start a MySQL 8 container 
Build and start the Spring Boot API container 
Map:
API → http://localhost:8081
DB is internal (db:3306 in the Docker network)



CHEAT SHEET 

MEMEBERS
POST    /api/members
GET     /api/members
GET     /api/members/{id}

GET     /api/members/search/name?name={text}
GET     /api/members/search/by-membership-type?membershipType={ENUM}
GET     /api/members/search/by-phone?phone={digits}
GET     /api/members/search/by-tournament-start-date?startDate={YYYY-MM-DD}


TOURNAMENTS
POST   /api/tournaments
GET    /api/tournaments
GET    /api/tournaments/{id}

POST   /api/tournaments/{tournamentId}/members/{memberId}
GET    /api/tournaments/{tournamentId}/members

GET    /api/tournaments/search/by-start-date?startDate={YYYY-MM-DD}
GET    /api/tournaments/search/by-location?location={text}
