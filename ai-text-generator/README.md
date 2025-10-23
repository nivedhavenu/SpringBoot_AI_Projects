AI-powered support response template generator

- Implemented Spring Boot REST API to generate templates using Gemini AI
- Created frontend interface (index.html) for input and displaying results
- Integrated AI API with application properties configuration
- Added error handling and JSON request/response processing

***************

Step 1: Setting Up Your Google Gemini API Key

Before we dive into implementing our service, make sure you\’ve got your Gemini API key ready.
Visit Google AI Studio
Sign in with your Google account
google gemini ai sign in
Click on Get API key in the menu
get api key
Click Create API key if you don't already have one
create api key
Select a project. If project doesn\’t exist, create a new project and then continue with API key creation
create project
Copy your API key for later use (you'll need it to authenticate requests)

Note: The Gemini API offers a free trial that includes approximately 60 queries per minute, which is more than sufficient for this lab.

***************

ensure the API key obtained in Step 1 in the placeholder for gemini.api.key.: (in application.properties file)

Ensure you’ve replaced the placeholder API key in the application.properties file

***************

Run the application using:

cd /home/project/csc
mvn spring-boot:run

run your Spring Boot application first (for example, with mvn spring-boot:run), then access your index.html via the proxied URL provided by the Cloud IDE, usually in the format:

https://<your-username>-8080.<proxy-domain>/index.html

***************