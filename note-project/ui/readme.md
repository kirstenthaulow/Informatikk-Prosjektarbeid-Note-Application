# Notes app

The ui module is responsible for the application's user interface. It contains the [App.java](note-project/ui/src/main/java/note/ui/App.java) class, which is resposible for launching the app, and the [NoteAppController.java](note-project/ui/src/main/java/note/ui/NoteAppController.java) which handles user interactions and lunks for the UI to the application's internal logic. The UI i s defined in FXML files located in resources folder, such as [mainview.fxml](note-project/ui/src/main/resources/note/ui/mainview.fxml) and [allNotes.fxml](note-project/ui/src/main/resources/note/ui/allNotes.fxml).

The app is designed to allow users to write, save and view notes stored locally in a JSON file.

Tests for the classes in UI is located inside the test folder.

---
## Description
This is a simple notes application where users can input teext into a form and save it. Users acan also view previously saved notes, which are stores in the JSON file. The application consists of a main view for creating new notes and a secondary view for viewing all stored notes.

#### App.java
The App class initializes the main application window, setting the stage and loading the initial FXML layout. It specifies the window title and size.

#### NoteAppController.java
The NoteAppController class manages the app's functionality:

##### Saving Notes:
 It collects user input (note title and content), creates a new Note object, formats the current timestamp, and stores the note data in a JSON file using the NoteHandler class.
##### Switching Scenes: 
It can switch between the main note creation view and the view for displaying all saved notes.
##### Displaying Notes: 
It reads all notes from the JSON file and updates the UI to show the stored notes.

##### showSelectedNotes: 
Displays the content of the selected note. It updates the note title and content fields with the details of the selected note.

##### filterNotes: 
Filters the notes based on the user’s search input. It searches through all saved notes and adds those containing the search text in the title or content to the ListView. 
___
#### FXML Files
mainview.fxml: Defines the layout for creating and saving a new note.
allNotes.fxml: Defines the layout for viewing previously saved notes.

## Testing

### AppTest
This test ensures the main UI components—such as the "Save Note" button, note area, and title field—are correctly loaded and present when the JavaFX application starts.

### ControllerTest
The ControllerTest class tests key UI functionalities in the JavaFX note-taking app. It verifies that notes can be saved and displayed correctly, ensuring UI components are initialized and functioning as expected. The tests simulate user actions like entering note details, saving notes, and switching between scenes.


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


