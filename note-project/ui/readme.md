# User Interface

The ui module is responsible for the application's user interface. It contains the [App.java](/note-project/ui/src/main/java/note/ui/App.java) class, which is resposible for launching the app, and several controllers, which handles user interactions, connecting the UI to the application's internal logic. The UI i s defined in FXML files located in resources/note/ui folder. The module ensures navigation between views and allows the user to write, view and manage notes, which are saved in JSON.

Tests for the classes in UI is located inside the test folder.

## Description
This is a simple notes application where users can input teext into a form and save it. Users acan also view previously saved notes, which are stores in the JSON file. The application consists of a main view for creating new notes and a secondary view for viewing all stored notes.

## UI structure
```bash
src/
  └── main/
      └── java/
          └── note/
              └── ui/
                  ├── AllNotesController.java
                  ├── App.java
                  ├── MainViewController.java
                  ├── ViewNoteController.java
                  └── module-info.java
  └── resources/
      └── note/
          └── ui/
              ├── allNotes.fxml
              ├── mainview.fxml
              └── viewNote.fxml
test/
  └── java/
      └── note/
          └── ui/
              ├── AppTest.java
              └── ControllerTest.java
notes.json
pom.xml
```

---

## Overview
The user interface consists of several views that are managed by different controllers. Each controller is associated with a corresponding FXML file and controller class to manage user interactions.

### Controllers

#### App.java
The App class initializes the main application window, setting the stage and loading the initial FXML layout. It specifies the window title and size.

#### MainViewController.java
This controller manages the main view where the user create new notes. It handles user input and integrates with the persistence layer to save notes in JSON format. It also allows navigation to the view where the user can see all their saved notes. The controller also provides navigation to the allNotesView. 

#### AllNotesController.java
This controller manages the view that displays all previously saved notes. It provides functionality to load, display, filer and delete notes from a list, which is stores in a JSON file. The controller interacts with the NoteHandler. The controller also provides navigation to both the mainView and viewNote.

#### ViewNoteController.java
This controller handles displaying the details of a selected note. When the note is selected from the list in the allNOtesView, this view is shown to display yhe notes title and content. This controller also has the edit note method which makes is possible for the user to edit the selected note.
___
### FXML Files
#### mainview.fxml: 
Defines the layout for creating and saving a new note.

#### allNotes.fxml: 
Defines the layout for viewing previously all previously saved notes, searching notes and deleting them.

#### viewNote.fxml:
Defines the layout for displaying the full content of a selected note.


## Testing

### AppTest.java
This test ensures the main UI components—such as the "Save Note" button, note area, and title field—are correctly loaded and present when the JavaFX application starts.

### ControllerTest
The ControllerTest class tests key UI functionalities in the JavaFX note-taking app. It verifies that notes can be saved and displayed correctly, ensuring UI components are initialized and functioning as expected. The tests simulate user actions like entering note details, saving notes, and switching between scenes. /// HER MÅ DET LEGGES TIL MER!!


---
## How to run the app

```bash
# navigate to the modeules-template directory:
% cd note-project

# maven install:
% mvn clean install # -DskipTests if you want to skip the tests
# note: 

# navigate to the ui directory:
% cd ui

# run the app
% mvn javafx:run
```
---


## User stories

- As a student I should be able to write down my notes and have them saved in a file, so that I can return and review them later.
- I should be able to switch between creating new notes and viewing all my saved notes.
- I should be able to filter my notes by title, edit them and delete them.


