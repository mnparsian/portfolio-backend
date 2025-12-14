@echo off
echo Starting Mahdi Nazari Portfolio Backend...
echo.

set /p MAIL_USER="mnparsian@gmail.com"
set /p MAIL_PASS="nisktuegfmflzdps"

echo.
echo Starting Spring Boot App...
java -jar target\portfolio-backend-0.0.1-SNAPSHOT.jar --spring.mail.username=%MAIL_USER% --spring.mail.password=%MAIL_PASS% --app.contact.recipient=%MAIL_USER%

pause
