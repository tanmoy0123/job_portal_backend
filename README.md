🚀 Career Portal Backend

A secure microservices-based backend for managing career portal operations.It provides user authentication with JWT & OAuth, job postings, candidate applications, notifications, and analytics. Built with Spring Boot, Spring Cloud, and PostgreSQL, it follows a modular and scalable architecture.

🚀 Features

🔐 User Authentication

Login with username/password

OAuth2 integration for secure access

Role-based access control (Admin / Recruiter / Candidate)

💼 Job Management

Create, update, delete, and list job postings

Job categories and tags

Search-enabled jobs

📄 Application Management

Submit applications for jobs

Track application status

Metadata for interviews and offers

📢 Notifications

Email & push notifications

Event-driven (Kafka / RabbitMQ)

🔎 Search Service

Elasticsearch-powered job discovery

📊 Analytics

Job views, application tracking, conversion metrics

⚡ Infrastructure Services

API Gateway for routing requests

Config Service for centralized configuration

Discovery Service for service registration

🛠 Tech Stack

Backend: Java 17+, Spring Boot, Spring Cloud

Authentication: Spring Security, JWT, OAuth2

Database: PostgreSQL (per service), Redis (caching)

Messaging: Kafka / RabbitMQ

Search: Elasticsearch

Deployment: Docker, Kubernetes

Monitoring: Prometheus, Grafana, ELK stack
