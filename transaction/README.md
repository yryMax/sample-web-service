### System Requirement 
The system is only verified to work on **jdk17, Gradle 8 and Windows11**

### How to Run

```
cd transaction
gradle build
gradle bootRun
```

### How to Test

**For unit testing**

```
cd transaction
gradle test //test only
gradle jacocoTestReport //generate the test coverage report under ./transaction/build/jacocoHtml
```

**CK metrics for modularity**

```
cd transaction
gradle runCK // metric report is under ./transaction/CK/
gradle checkCKMetrics //verify ck rules on the project
```

### API documentation

`/makeTransaction`

**usage**: The user sends the productid and id from both lease parties, and it returns an URL from Stripe for the user to pay, after the payment is finished, the transaction record is added to the database. db won't be modified if the payment is aborted, 3min no pay is assumed as aborted. Note the user cannot see if the payment is successful from the response, instead the stripe URL redirect them to a success or failure page accordingly.

**example**:

```
POST https://127.0.0.1:8086/makeTransaction
{
    "buyerId": "buyer",
    "sellerId": "seller456",
    "productId": "productShouldFail",
    "start_date": "2024-10-15T09:00:00",
    "duration": 5000,
    "price": 100
}
```

`/getHistory`

**usage**: The user can see its transaction history by setting his id as a buyer or a seller. This API doesn't check the validity of the id, but it gives `400 BAD` if buyerid and sellerid both are set as parameters.

**example**:

```
GET https://localhost:8086/getHistory?buyerId=buyer

Response Body
[
    {
        "id": "ead2078f-9d59-4d72-afed-0e73145fc4df",
        "buyerid": "buyer",
        "sellerid": "seller456",
        "productid": "productShouldSuccess",
        "transaction_date": "2024-10-12T01:19:20.316+00:00",
        "start_date": "2024-10-15T09:00:00.000+00:00",
        "duration": 5000
    }
]
```

`/failure` + `/success`

**usage**: The redirect URL for users to check if their payment is successful, they should only be used by the Stripe service.


`/transfer/addTransfer`

**usage**: The lessee can add the prisoner's information, prisoners' personal info is not saved, we only track the transfer status, prisoners are anonymous, and they get a unique 6-digit ID after their transfer record is added.

**example**:
```
POST https://localhost:8086/transfer/addTransfer
{
  "tid": "ead2078f-9d59-4d72-afed-0e73145fc4df",
  "start_place": "QAQ",
  "status": "WAITING_FOR_TRANSFER"
}

Response Body
[
    {
        "id": "930052",
        "start_place": "New York",
        "status": "WAITING_FOR_TRANSFER"
    },
    {
        "id": "849750",
        "start_place": "QAQ",
        "status": "WAITING_FOR_TRANSFER"
    },
]
```
`/transfer/updateStatus`

**usage**: The lessee can update a prisoner's transfer information by providing its unique id. The updated record is returned.

**example**:
```
GET https://localhost:8086/transfer/updateStatus?transfer_id=930052&status=RELEASED


Response Body
{
    "id": "930052",
    "start_place": "New York",
    "status": "RELEASED"
}
```

