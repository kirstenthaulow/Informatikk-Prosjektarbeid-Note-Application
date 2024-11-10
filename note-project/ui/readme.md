# User Interface

The ui module is responsible for the application's user interface. It contains the [App.java](note-project/ui/src/main/java/note/ui/App.java) class, which is resposible for launching the app, and several controllers, which handles user interactions. The UI accesses the internal logic through a REST API. The controllers sends method calls to the data access layer. The data access layer then sends HTTP requests to the noteController int the rest module. Its this way the UI now access the json fil and core logic.The UI i s defined in FXML files located in resources/note/ui folder. The module ensures navigation between views and allows the user to write, view and manage notes, which are saved in a REST API

Tests for the classes in UI is located inside the test folder.


## UI structure
```bash
ui/
└── src/
    ├── main/
    │   ├── java/
    │   │   └── note/
    │   │       ├── access/
    │   │       │   └── DataAccessLayer.java
    │   │       └── ui/
    │   │           ├── AllNotesController.java
    │   │           ├── App.java
    │   │           ├── MainViewController.java
    │   │           ├── ViewNoteController.java
    │   │           └── module-info.java
    │   └── resources/
    │       └── note/
    │           └── ui/
    │               ├── allNotes.fxml
    │               ├── mainview.fxml
    │               ├── styles.css
    │               └── viewNote.fxml
    └── test/
        └── java/
            └── note/
                └── ui/
target/
notes.json
pom.xml
readme.md
.gitignore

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
There is tests for each controller, the app.java file and the data access layer in the test folder. More about the cover results in the release 3 documentation.


## User stories

- As a student I should be able to write down my notes and have them saved in a file, so that I can return and review them later.
- I should be able to switch between creating new notes and viewing all my saved notes.
- I should be able to filter my notes by title, edit them and delete them.


