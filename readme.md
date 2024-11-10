# GR2443 - IT1901 - The Note Project
This is group 43's project in the course IT1901. We have made a note app that lets a user create notes, delete notes, edit notes and search its previous notes. More info about the note project in itself can be found [here](note-project\ui\readme.md).

### Technologies used
- [**_Java_ 17.0.12**](https://www.oracle.com/java/technologies/downloads/#java17)
- [**_Maven_ 3.9.4**](https://maven.apache.org/download.cgi)
- [**_JavaFX_ 17.0.8**](https://mvnrepository.com/artifact/org.openjfx)
- [**_Jacoco 0.8.12_**](https://www.eclemma.org/jacoco/)
- [**_Checkstyle 3.5.0_**](https://checkstyle.sourceforge.io)
- [**_Spotbugs 4.8.6.0_**](https://spotbugs.github.io/)
- [**_Springboot 3.1.5_**](https://mvnrepository.com/search?q=spring+boot)
- [**_Gson 2.9.1_**](https://mvnrepository.com/artifact/com.google.code.gson/gson)

 Note: We did experience for one of the tests in rest module that it returned one error for the PCs running on Java 21, but not on 17. The project do use Java 17 so we figured this was not a problem. The rest of the app also runs fine on Java 21.

<div style="display: flex; align-items: center;">
    <a href="https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2443/gr2443?new" style="display: flex; align-items: center;">
        <img src="assets/eclipse-che.png" width="90" height="50"/>
    <h3>Open with Eclipse Che</h3>
    </a>
</div>

---
### Project Structure
```
├── assets
├── gr2443
│   └── docs
│       ├── release1
│       ├── release2
│       └── release3
│           └── diagrams
├── note-project
│   ├── .vscode
│   ├── config
│   ├── core
│   │   └── src
│   │       ├── main
│   │       │   └── java
│   │       │       └── note
│   │       │           ├── core
│   │       │           └── serializers
│   │       └── test
│   │           └── java
│   │               └── note
│   │                   ├── core
│   │                   └── serializers
│   ├── persistence
│   │   └── src
│   │       ├── main
│   │       │   └── java
│   │       │       └── note
│   │       │           └── persistence
│   │       └── test
│   │           └── java
│   │               └── note
│   │                   └── persistence
│   ├── rest
│   │   └── src
│   │       ├── main
│   │       │   └── java
│   │       │       └── note
│   │       │           └── rest
│   │       └── test
│   │           └── java
│   │               └── note
│   │                   └── rest
│   └── ui
│       └── src
│           ├── main
│           │   ├── java
│           │   │   └── note
│           │   │       ├── access
│           │   │       └── ui
│           │   └── resources
│           │       └── note
│           │           └── ui
│           └── test
│               └── java
│                   └── note
│                       └── ui
```


### Release Documentation
__[- Release 1 -](/gr2443/docs/release1/release1.md)__
__[- Release 2 -](/gr2443/docs/release2/release2.md)__
__[- Release 3 -](/gr2443/docs/release3/release3.md)__

### Further documentation about each module
The project has further documentation about each module. The documentation can be found inside each module. 
__[- Core module -](note-project\core\readme.md)__
__[- Persistence module -](note-project\persistence\readme.md)__
__[- UI module -](note-project\ui\readme.md)__
__[- rest module -](note-project\rest\readme.md)__


---

### Building and running the project

The project uses Maven for building and running.
The project uses JUNIT 5 for testing its code.

To run the project correct, you have to run the spring boot server before running the tests or the app.

To build the project, run  `mvn clean install` from the root directory (the note-project folder). This will execute all tests, quality checks and build the project.

To run the project, you’ll need to start from the **UI**- module. Then run `mvn javafx:run`. Note that you must first run `mvn clean install` on the modules that UI depends on.

A further guide and examples on how to run the applicaton can be found in the note-project [readme file](note-project\ui\readme.md).

---
### Testing of the project
The project uses JUNIT 5 for testing its code. There is a test folder in each module that tests the methods of the module. Jacoco is used to track the test coverage in each module. A further guide and examples on how to run tests and jacoco reports can be found in the note-project [readme file](note-project\ui\readme.md).

---
## Contributors

Gaute Greiff Flægstad <br>
Laurits Bjørhovde Rossebø <br>
Nora Marie Thon Børaas <br>
Kirsten Sunde Thaulow