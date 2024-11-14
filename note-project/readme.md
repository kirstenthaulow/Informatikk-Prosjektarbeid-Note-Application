# Note-project
---
## Project description 
The Note app is an application that allows users to create, manage and organize personal notes. The apps main screen displays a area where the user can write its new note and save it. Or the user can navigate to another view that shows all the notes in a list view, with each note showing its title. Users can select any note to view its full content along with its title. 

Users have the opportunity to add, edit, or delete notes. The user can edit the note directly in the note when selected to show. A search function allows for case-sensitive title searches, making it easy to locate specific notes.

The app doesnt allow duplicates in titles, we chosed to do this because it creates an unique ID for each title. It is also a natural choice considering that the user only can view the titles of the notes in the list view. This also make the way to edit a note more convinient. 

---

## How to run the app
Here is a tutorial on how to run the project with maven

```bash
# navigate to the app's directory
cd note-project #(if not)

# install the project
# skip tests because some of the tests
# won't work without springboot running
mvn clean install -DskipTests

# access the rest module
cd rest

# run spring boot
# keep this terminal running
mvn spring-boot:run

# open a new terminal
cd note-project

# access the ui module
cd ui

# run the app
mvn javafx:run
```

## How to run the app in Eclipse Che

- Follow the link from readme in root
- Follow the guide for how to run the app
- Open endpoints-tab in the left corner
- Navigate to 6080-tcp-desktop-ui and click open in new tab, or copy endpoint URL and paste in a new tab

---
## User stories

- As a student, I should be able to write down my notes and have them saved in a file, so that I can return and review them later.
- As a student, I should be able to view all my saved notes, so that I can eaasily access them.
- As a student, I should be able to filter my notes by title, so I can keep them organized.
- As a student, I should be able to edit my notes that are already made, so that I can take a break from writing my note and come back later to finish it.
- As a student, I should be able to delete a selected file, so that I can keep my files tidy and organized.



## User Interface
A look into what the app looks like under different interactions with the application. 
#### The Main view
Mainview is the first page the user sees when they open the app. It gives the user 2 choices: to write a new note or to look into their prior notes.This is done by pressing the "show all notes" button.

![mainView](/gr2443\docs\release3\resources\release3_mainView.png)

#### AllNotes view
This is the page the user access when pressing the "show all notes" button in the main view. Here you can see a list of all the the notes the user has written in a easy and readable way.
 The user can search through the notes by using searching up titles. This filters the notes by its title and shows the notes that its title matches the prompt. The user can also delete notes and view the content of selected note.

![allNotesView](/gr2443\docs\release3\resources\release3_allNotesView.png)

#### viewNote view
This is the page that shows up when the user has selected a note and pressed the "view note" button. Here the user can see the notes full content and edit the conent if they want to.

![viewNoteView](/gr2443\docs\release3\resources\release3_viewNoteView.png)

### Filter Notes
Example of how it looks when the user filters notes by title.
![filterNoteView](/gr2443\docs\release3\resources\release3_filterNoteView.png)


---


## How to run tests and jacoco reports
It is also possible to  run tests for each module if thats wanted. You can do that by using `mvn clean install` or by using `mvn test` if you only want tu run the tests.
```bash
# navigate to the apps directory
cd note-project #(if not)

# Note:
# If you want to run the tests for the UI module or 
# the whole project you have to start the springboot server and for running springboot, the project needs to be installed

# prior to running the tests:
 mvn clean install -DskipTests

# access the rest module
cd rest

# run spring boot
mvn spring-boot:run

# if you want to run tests in a specific module, navigate to
# the desired directory:
cd core
# or
cd ui
# or
cd persistence
# or
cd rest

# run tests
mvn clean test
```

##### How to run Jacoco report

To create a Jacoco report, you have to first run the test in the module you want to see the results from. Then follow the steps below:

```bash
# navigate to the apps directory
cd note-project #(if not)

# run the Jacoco command
mvn jacoco:report
```

You can access the results in `target/site/jacoco/index.html`.Located in the module you wish seeing the results from. Summary and reflection of test results can be found in the [release3.md](gr2443/docs/release3/release3.md).

---
## Shippable product
This project is able to be shipped as a standalone application using jlink and jpackage. To ship the project, follow theese steps, assuming you have allready buildt the project.

```bash
# navigate to the apps directory
cd note-project 

# navigate to ui module
cd ui

# to run jlink
mvn javafx:jlink

# to run jpackage
mvn jpackage:jpackage
```




