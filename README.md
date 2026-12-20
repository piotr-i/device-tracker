# Device Tracker App

A simple app for tracking devices.

Built with:
- Spring Boot
- Java
- PostgreSQL
- Gradle

## Running the app locally

After cloning the repository setup local environment by copying DEV DB credentials into `.env` file:
```bash
cp .env.localdev .env
```

The project is set up to work locally with active `dev` profile.

### Docker

Use below command to build and run the app:
```bash
docker compose up --build
```
To stop the app container:
```bash
docker compose stop
```
To stop the app container and remove it, with wiping out data volumes:
```bash
docker compose down -v
```

For running the app locally you might run just the DB container:
```bash
docker compose up -d postgres
```

### Gradle
To build the app:
```bash
./gradlew clean build
```

To run the tests:
```bash
./gradlew clean build test
```

To run the app, with `dev` profile active:
```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
```

### Accessing the API

#### The OpenAPI generated docs

Available under: http://localhost:8080/swagger-ui/index.html

#### Accessing the endpoints

The project is set up to require *OAuth2 Bearer token* when communicating with its endpoints.

##### Example of http requests
**Brands**

Lookup list of brands:
```bash
curl --location 'http://localhost:8080/v1/brands' \
--header 'Authorization: Bearer JohnDoe'
```

Detailed information on a brand:
```bash
curl --location 'http://localhost:8080/v1/brands/01a21244-b578-7089-8014-1401dfd8fe2d' \
--header 'Authorization: Bearer JohnDoe'
```


**Devices**

List of devices filtered by *brandId*:
```bash
curl --location 'http://localhost:8080/v1/devices?brandId=01a21244-b578-7089-8014-1401dfd8fe2d' \
--header 'Authorization: Bearer JohnDoe'
```

List of devices filtered by *state*:
```bash
curl --location 'http://localhost:8080/v1/devices?state=AVAILABLE' \
--header 'Authorization: Bearer JohnDoe'
```

Creating new device (*POST*):
```bash
curl --location 'http://localhost:8080/v1/devices' \
--header 'Authorization: Bearer JohnDoe' \
--header 'Content-Type: application/json' \
--data '{
    "name": "New device",
    "brandId": "01a21244-b578-7089-8014-1401dfd8fe2d",
    "state": "AVAILABLE"
}'
```

Fetching details of a device:
```bash
curl --location 'http://localhost:8080/v1/devices/01a29282-368b-79b8-903f-6024e33dc44e' \
--header 'Authorization: Bearer JohnDoe'
```

Updating device data (*PATCH*):
```bash
curl --location --request PATCH 'http://localhost:8080/v1/devices/01a29282-368b-79b8-903f-6024e33dc44e' \
--header 'Authorization: Bearer JohnDoe' \
--header 'Content-Type: application/json' \
--data '{
    "state": "INACTIVE"
}'
```

Deleting device (*DELETE*):
```bash
curl --location --request DELETE 'http://localhost:8080/v1/devices/01a29282-368b-79b8-903f-6024e33dc44e' \
--header 'Authorization: Bearer JohnDoe'
```

## Application architecture
### Configuration

App configuration is split between 3 profiles: `prod`, `dev` and `test`.

`dev` profile is set for the app environment in the ccompose file, to enable testing in Docker during the development phase.

Configuration files can be found under:
- `src/main/resources`
- `src/test/resources`


### Data layer

The app facilitates `PostgreSQL` to persist the information.

Data is stored in `device_tracker_db` DB, and **Flyway** is used to manage structure and seeded data (look-up list of brands).
Migration scripts are available under: `src/main/resources/db`), they are automatically ran when building the app.

The app is using *Hibernate/JPA* to manage the entities and access the data.


### Tests

The codebase contains mix of unit and integration test. 

`WebMvcTest` is used to test integration between controllers and services.

`TestContainers` are used to test integration with the data layer.


### Security

The code contains basic configuration of the security layer, as a foundation for further build-out of the app.

The code is intended to use OAuth2 to protect access to the API.
Class `src/main/java/com/piotri/devicetracker/DevSecurityConfiguration.java` contains mocked version of the `JwtDecoder` to be used during development phase to enable access to the API (before proper integration with identity provider is defined).

### Error handling and logging

The app in current state has a single point where errors are handled and logged: `src/main/java/com/piotri/devicetracker/controller/ErrorHandler.java`.


## Potential plan for further development

The app requires further development. These are the candidates for the work, to make it *production-ready*:
- adding paging to the *GET* endpoint providing list of *brands*
- adding functionality allowing *CRUD* operations on *brands*
- extending filtering in the *GET* endpoint providing list of *devices* (i.e. allowing filtering with name of the brand) 
- adding *observability* layer, to collect metrics
- completing implementation of the *security* layer and integrating identity provider (e.g. *Keycloak*)
- optimizing app for the performance in prod environment
- optimizing tests for the performance in CI/CD pipelines


