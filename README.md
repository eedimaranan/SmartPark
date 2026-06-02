
# SmartPark

Simple parking management system built with Spring Boot.

---

## How to run

```bash
mvn clean install
mvn spring-boot:run
```

App runs on:

```
http://localhost:8080
```

---

## Login

```json
POST /auth/login
{
  "username": "admin",
  "password": "password"
}
```

Use the token in headers:

```
Authorization: Bearer <token>
```

---

## Main APIs

* POST /vehicle/register → register vehicle
* POST /parking/register → register parking lot
* POST /parking/checkin → park vehicle
* POST /parking/checkout → remove vehicle + cost
* GET /parking/{lotId}/status → occupancy
* GET /parking/{lotId}/vehicles → parked vehicles

---

## Database

H2 in-memory database

Console:

```
http://localhost:8080/h2-console
```

JDBC:

```
jdbc:h2:mem:smartpark
```

---

## Notes

* Vehicles cannot park twice at the same time
* Parking cost is based on minutes
* Scheduler removes vehicles after 15 minutes
* JWT is required for all APIs except login

---

## Postman
## Login
curl --location 'http://localhost:8080/auth/login' \
--header 'Content-Type: application/json' \
--data '{
"username": "admin",
"password": "password"
}'

## Register Vehicle
curl --location 'http://localhost:8080/vehicle/register' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <token>' \
--data '{
"licensePlate": "ABC-106",
"ownerName": "Juan Dela Cruz",
"vehicleType": "CAR"
}'

## Register Parking
curl --location 'http://localhost:8080/parking/register' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <token>' \
--data '{
"lotId": "L2",
"location": "Basement",
"capacity": 3,
"costPerMinute": 2.5
}'

## Parking Checkin
curl --location 'http://localhost:8080/parking/checkin' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <token>' \
--data '{
"licensePlate": "ABC-106",
"parkingLot": "L1"
}'

## Parking Checkout
curl --location 'http://localhost:8080/parking/checkout' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <token>' \
--data '{
"licensePlate": "ABC-106"
}'

## Parking Status
curl --location 'http://localhost:8080/parking/L1/status' \
--header 'Authorization: Bearer <token>'

## Parking Vehicle
curl --location 'http://localhost:8080/parking/L1/vehicles' \
--header 'Authorization: Bearer <token>'