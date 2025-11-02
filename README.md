# RAG Chat Storage Microservice

A Spring Boot microservice for storing and managing chat histories with RAG (Retrieval-Augmented Generation) capabilities.

## Features

- **Chat Session Management**: Create, read, update, delete chat sessions
- **Message Storage**: Store and retrieve chat messages with context metadata
- **RAG Integration**: Document upload and vector-based similarity search
- **API Key Authentication**: Secure all endpoints with API key validation
- **Rate Limiting**: Prevent API abuse with configurable rate limits
- **Health Checks**: Monitor service health and database connectivity
- **OpenAPI Documentation**: Auto-generated API documentation
- **Docker Support**: Easy deployment with Docker and Docker Compose

## Technology Stack

- **Backend**: Spring Boot 3.2.7, Java 17
- **Database**: PostgreSQL with pgvector extension
- **AI/ML**: OpenAI GPT-3.5-turbo, OpenAI Embeddings
- **Vector Database**: pgvector for similarity search
- **Security**: Spring Security with API Key authentication
- **Documentation**: SpringDoc OpenAPI 3
- **Containerization**: Docker, Docker Compose

## Quick Start

### Prerequisites

- Java 17+
- Maven 3.6+
- Docker and Docker Compose
- OpenAI API key

### 1. Clone and Setup

```bash
git clone <repository>
cd rag-chat-service