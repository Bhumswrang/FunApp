Now you should be able to access the endpoints:


**Register a new user:**

curl -X POST http://localhost:8080/api/users/register \
-H "Content-Type: application/json" \
-d '{
"username": "newuser",
"password": "password123",
"email": "newuser@example.com"
}'


**Get all users (with authentication):**

curl -u admin:admin123 http://localhost:8080/api/users?page=0&size=10&sort=createdAt,asc
Add multiple users (admin only):
bash
curl -X POST http://localhost:8080/api/users/admin/bulk \
-H "Content-Type: application/json" \
-u admin:admin123 \
-d '[{
"username": "user1",
"password": "pass123",
"email": "user1@example.com",
"role": "ROLE_USER"
}]'


**Add multiple users (admin only):**

curl -X POST http://localhost:8080/api/users/admin/bulk \
-H "Content-Type: application/json" \
-u admin:admin123 \
-d '[{
"username": "user1",
"password": "pass123",
"email": "user1@example.com",
"role": "ROLE_USER"
}]'

And "/hello" nad "/" for testing