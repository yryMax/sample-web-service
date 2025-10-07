## Getting Start

### Description

The purpose of this sub-project(containing Operator-backend, Operator-backend-llmAssist, operator-frontend) is to provide prison administrators with the ability to upload prison information. We have also added chatGPT to assist in analyzing the information text.

### Usage

#### 1. backend databases configuration
assume you have followed instructions in 2fa sub-project. pls run  
```
mysql -u root -p # enter your password

use totpdb;
CREATE TABLE prisons (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    location VARCHAR(255),
    established_year INT,
    lessor_id INT,
    Price FLOAT
);
show tables;
```
output results shoule be:
```
mysql> show tables;
+--------------------+
| Tables_in_totpdb   |
+--------------------+
| prisons            |
| users              |
| verification_token |
+--------------------+
3 rows in set (0.00 sec)
```
Similarly, fill this property with the password of your mysql.
```
spring.datasource.password=
```

#### 2. run basic backend.
```
cd Operator-backend
mvn spring-boot:run
```

#### 3. run llm-assist extra service
```
cd Operator-backend-llmAssist
python app.py
```

#### 4. run frontend
```
cd operator-frontend
npm run serve
```

### APIs
#### 1. checkPrisonAvailability
```
URL: /api/prison/checkPrisonAvailability
parameters:
    {
        "prisonId" : integer
    }
returns: (focus on partial fields below)
    {
        "isAvailable" : bool
        "ifExist"  : bool
        "ifBought" : bool
    }
description:
    Check if the prison with id prisonId is available for rent
```

### 2. leasePrisonTo
```
URL: /api/prison/leasePrisonTo
parameters: (focus on partial fields below)
    {
        "prisonId" : integer
        "userId" : interger
    }
returns:
    {
        "transSuccess" : bool
    }
description:
    lease prison prisonId to user userId
```

### 3. cancelLeasePrisonFrom
```
URL: /api/prison/cancelLeasePrisonFrom
parameters: (focus on partial fields below)
    {
        "prisonId" : integer
    }
returns:
    {
        "cancelSuccess" : bool
    }
description:
    cancel the order of prison prisonId
```

### 4. reqPrice
```
URL: /api/prison/reqPrice
parameters: (focus on partial fields below)
    {
        "prisonId" : integer
    }
returns:
    {
        exist: boolean
        price: Float
    }
description:
    require price of prison prisonId, if not exist, exist will be false
```

### prison operator demo

analyse prison description uploaded by user and construct partial conditions automatically.

for example, fill with paragraphs below:  

```
Nestled in a tranquil region surrounded by rolling hills and lush greenery, Sunshine Women’s Prison has become a space of transformation for many women. With its coordinates at 30.1234° N latitude and 120.9876° E longitude, the prison stands as a symbol of hope amidst challenges. It operates at a medium security level, allowing inmates a certain degree of freedom while ensuring their safety and the security of the facility.

The prison is designed to foster personal growth, offering a range of programs that focus on education and vocational training. Inmates can immerse themselves in classes ranging from literacy and academic subjects to hands-on skills like cooking and crafting. This holistic approach aims to equip them with the tools they need for reintegration into society.

In addition to practical skills, the prison emphasizes mental health support, featuring regular counseling sessions and group activities. These initiatives help the women navigate their emotions and experiences, creating a nurturing environment that promotes healing and reflection.

Sunshine Women’s Prison strives to create a sense of community among the inmates, encouraging them to support one another on their journeys. The aim is not just to serve time, but to emerge stronger and more capable, ready to embrace the future.

```

![](pics/pic1.png)

click auto extractioin and get fields automatically filled as many as possible.

![](pics/pic2.png)

click upload, and upload successfully
![](pics/pic3.png)

backend records
![](pics/pic4.png)
