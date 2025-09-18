

You're testing a "User Registration" form on a web app located at:

 

https://test-app.example.com/register

The form includes the following fields:

Username (text input)
Email (text input)
Password (text input)
Confirm Password (text input)
Age (number input)
Submit (button) 

Validation Rules: 

All fields are required
Email must be valid (e.g., name@example.com)
Password and Confirm Password must match
Password must be at least 8 characters
Age must be >= 18
Success message shown on successful registration
Error messages shown for each invalid field



1. User register with valid input -> Success Message
2. User tries to registering again with already registered email -> an error message should get displayed
3. User with Age = 19 , should be allow to register -> Success Message
4. User with Age = 18, should be allow to register -> Success Message
5. user with Age < 19 , click on register -> An error message should get displayed
6. User with Age as string /text -> An error message should get displayed
7. When user type the email invalid format (sdfds@asds') -> An error message should get displayed
8. When Password and Confirm Password is mismatch -> An error message should get displayed
9. When password length  < 8  -> An error message should get displayed
10. When password length  = 8  -> Success Message
11. When password length  = 9 -> Success Message


# Redefined Cases
**1. User register with valid input -> Success Message
2. User tries to registering again with already registered email -> an error message should get displayed
3. User with Age = 18, and Password length = 9 should be allow to register -> Success Message
4. User with Age = 19,  and Password length = 8 should be allow to register -> Success Message**
5. user with Age < 18 , click on register -> An error message should get displayed
6. User with Age as string /text -> An error message should get displayed
7. When user type the email invalid format (sdfds@asds') -> An error message should get displayed
8. When Password and Confirm Password is mismatch -> An error message should get displayed
9. When password length  < 8  -> An error message should get displayed
10. When user empty fields -> An error message should get displayed
11. When user refresh the page, -> The fields should get cleared

Load Testing:
12. VUsers with Count 50 with think time 10-20 seconds and when fill & submit the registration -> The response time for the 99% users should get the response in 5 seconds. Ramp up -> 1
13. 