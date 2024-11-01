

## How to run the REST api

```bash
cd rest

mvn spring-boot:run
```

The API endpoint will be located at http://localhost:8080/note-project/notes

The console for the database is located at http://localhost:8080/h2-console

where: <br>
JDBC URL: jdbc:h2:file:./db/note-db <br>
Username: sa <br>
Password: password