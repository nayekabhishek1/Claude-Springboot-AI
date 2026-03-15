# Claude AI Integration with Spring Boot

This is a demo project demonstrating the integration of Claude AI with Spring Boot using Spring AI framework. The application generates Java code snippets with corresponding unit tests based on user prompts and saves them to the filesystem.

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- Anthropic API key (for Claude AI access)

## Installation

1. Clone the repository.
2. Navigate to the project directory.
3. Run `mvn clean install` to build the project.

## Configuration

Set the Anthropic API key as an environment variable:

```bash
export ANTHROPIC_API_KEY=your_api_key_here
```

## Running the Application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## Usage

- Access the root endpoint `http://localhost:8080/` via a GET request.
- The application will prompt Claude AI to generate a Java class with math operations (beyond basic arithmetic) and its corresponding unit tests.
- The generated code and tests are saved to `src/main/resources/generated/`.

## API Endpoints

- `GET /`: Generates and returns a `Code` object containing the generated Java code and test code.

## Technologies Used

- Spring Boot 4.0.3
- Spring AI 2.0.0-M2
- Anthropic Claude (via Spring AI)
- Lombok
- Maven

## Reference Documentation

- [Spring AI Anthropic Chat](https://docs.spring.io/spring-ai/reference/api/chat/anthropic-chat.html)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/4.0.3/reference/)
