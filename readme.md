# GR2443 - IT1901 - The Note Project
This is group 43's project in the course IT1901. We have made a note app that lets a user create notes, delete notes, edit notes and search its previous notes. More info about the note project in itself can be found [here](note-project\ui\readme.md).

### **_Technologies used_**
- [**_Java_ 17.0.8**](https://www.oracle.com/java/technologies/downloads/#java17)
- [**_Maven_ 3.9.4**](https://maven.apache.org/download.cgi)
- [**_JavaFX_ 17.0.8**](https://mvnrepository.com/artifact/org.openjfx)
- [**_Jacoco 0.8.12_**](https://www.eclemma.org/jacoco/)
- [**_Checkstyle 3.5.0_**](https://checkstyle.sourceforge.io)
- [**_Spotbugs 4.8.6.0_**](https://spotbugs.github.io/)
- [**_Springboot 3.1.5_**](https://mvnrepository.com/search?q=spring+boot)
- [**_Gson 2.9.1_**](https://mvnrepository.com/artifact/com.google.code.gson/gson)


<div style="display: flex; align-items: center;">
    <a href="https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2443/gr2443?new" style="display: flex; align-items: center;">
        <img src="assets/eclipse-che.png" width="90" height="50"/>
    <h3>Open with Eclipse Che</h3>
    </a>
</div>

---
### **_Project Structure_**

Her legges til en struktur når alt er ferdig.
A more detailed structure overview for each module can be found in the documentation for each module. 

## _Release Documentation_
__[- Release 1 -](/gr2443/docs/release1/release1.md)__
__[- Release 2 -](/gr2443/docs/release2/release2.md)__
__[- Release 3 -](/gr2443/docs/release3/release3.md)__

## Further documentation about each module
The project has further documentation about each module. The documentation can be found inside each module. 
__[- Core module -](note-project\core\readme.md)__
__[- Persistence module -](note-project\persistence\readme.md)__
__[- UI module -](note-project\ui\readme.md)__
__[- rest module -](note-project\rest\readme.md)__


---

### Building and running the program

The project uses Maven for building and running.

To build the project, run  `mvn install` from the root directory (the note-project folder). This will execute all tests, quality checks and build the project.

To run the project, you’ll need to start from the **UI**- module. Then run `mvn javafx:run`. Note that you must first run `mvn install` on the modules that UI depends on.

A further guide on how to run the applicaton can be found in the note-project [readme file](note-project\ui\readme.md).


## _Testing_
The project uses JUNIT 5 for testing its code. To run these tests follow the steps below:

```bash
# navigate to the apps directory
cd note-project #(if not)

# run all tests
mvn clean install

# if you want to run tests in a specific module, navigate to a desired directory:
cd core
# or
cd ui
# or
cd persistence
# or
cd rest

# run tests
mvn test
```

##### How to run Jacoco report

To create a Jacoco report, you have to first run the test in the module you want to see the results from then follow the steps below:

```bash
# navigate to the apps directory
cd note-project #(if not)

# run the Jacoco command
mvn jacoco:report
```

You can access the results in `target/site/jacoco/index.html`.Located in the module you wish seeing the results from.



## _Contributors_

Gaute Greiff Flægstad <br>
Laurits Bjørhovde Rossebø <br>
Nora Marie Thon Børaas <br>
Kirsten Sunde Thaulow