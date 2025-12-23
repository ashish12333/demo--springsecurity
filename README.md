## 🎥 Project Demo Video
[Click here to watch the demo](https://docs.google.com/videos/d/1npma-OBMHwt6U_pinhNVZKrroT24vmmwqBgaVMqF6DQ/edit?usp=drive_link)

### 🔐 JWT Authentication Flow
1. GET API without token → Unauthorized
2. POST /login → JWT token generated
3. Token passed in Authorization header
4. GET API with token → Data returned

### 🗄 Password Storage
- Passwords are securely stored in MySQL using BCrypt hashing
- Plain text passwords are never saved in the database





