## Getting Start

### Abstraction
This sub-project, 2fa(containing 2fa-frontend and 2fa-backend), The purpose of this project is to implement a two-step authentication method, including password-email two-step authentication when registering, and password-OAuth2 two-step authentication when logging in.

### Usage

#### 1. create database (assume mysql is installed)
```
mysql -u root -p # then enter your password

create database totpdb;
use database totpdb;
CREATE TABLE users (
    username VARCHAR(255) NOT NULL PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    secret VARCHAR(255),
    activated BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE verification_token (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    token VARCHAR(255) NOT NULL,
    username VARCHAR(255) NOT NULL,
    expiry_date DATETIME NOT NULL,
    FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE
);
show tables;
```

Make sure output results are like:
```
mysql> show tables;
+--------------------+
| Tables_in_totpdb   |
+--------------------+
| users              |
| verification_token |
+--------------------+
2 rows in set (0.00 sec)
```

#### 2. configure database in spring boot.
open 2fa-backend\src\main\resources\application.properties and  
fill this property with your mysql password
```
spring.datasource.password=
```

#### 3. run the backend
```
cd 2fa-backend
mvn spring-boot:run
```

#### 4. run the frontend
```
cd 2fa-frontend
npm run serve
```

### Demonstration

### 1. Registration

visit localhost:8080/user, turn to the registration page.
![alt text](pics/pic1.png)
Enter your email and other properties.
Click Register, there should be a record in backend database.
![alt text](pics/pic2.png)
![alt text](pics/pic3.png)

And user receive a verification email
![alt text](pics/pic4.png)

click the link and the system then activate the account.
the **activated** field turns to 1 from 0  
withoud this procedure, the user can't login.

![alt text](pics/pic5.png)
![alt text](pics/pic6.png)


### 2. Login

visit localhost:8080/user, enter a valid account
![alt text](pics/pic7.png)

if the account is activated and the password is correct,
then, google authenticator.
![alt text](pics/pic8.png)

use google authenticator app to scan the QR code and get the 6-digit password.
![alt text](pics/pic9.jpg)

enter the password(automatically update per 60s), login successfully.
![alt text](pics/pic10.png)