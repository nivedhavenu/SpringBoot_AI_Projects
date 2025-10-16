Build a simple customer support chatbot backend using Spring Boot and Google’s Gemini AI API. This chatbot will take customer queries, send them to the Gemini AI model, and return helpful responses.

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
Run the application using:

cd /home/project/csc
mvn spring-boot:run

***************

/chat sample requests:
curl -X POST "https://${USERNAME}-8080.${PROXY_DOMAIN}/api/chatbot/chat" \
-H "Content-Type: application/json" \
-d '{"query": "How do I reset my password?"}'

/enhancedChat sample requests:
curl -X POST "https://${USERNAME}:8080/api/chatbot/enhancedChat" \
-H "Content-Type: application/json" \
-d '{"query": "I was charged twice for my subscription"}'

curl -X POST "https://${USERNAME}:8080/api/chatbot/enhancedChat" \
-H "Content-Type: application/json" \
-d '{"query": "How do I change my password?"}'

curl -X POST "https://${USERNAME}:8080/api/chatbot/enhancedChat" \
-H "Content-Type: application/json" \
-d '{"query": "The app keeps crashing when I try to upload photos"}'