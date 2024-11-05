# Note-project
## Project description 
---
The Note app is an application that allows users to create, manage and organize personal notes. The apps main screen displays a area where the user can write its new note and save it. Or the user can navigate to another view that shows all the notes in a list view, with each note showing its title. Users can select any note to view its full content along with its title. 

Users can add, edit, or delete notes. The user can edit the note directly in the note when selected to show. A search function allows for case-sensirive title searches, making it easy to locate specific notes. 

---
## User Interface
#### Main view
mainview is the first page the user sees when they open the app.

![mainView](/assets\release3_mainView.png)

#### AllNotes view
This is the page the user accesses when pressing the "show all notes" button in the main view. Here you can see a list of all the titles of the notes the user has written. The user can also filter through the titles, delete notes and view the content of selected note.

![allNotesView](/assets\release3_allNotesView.png)

#### viewNote view
This is the page that shows up when the user has selected a note and pressed the "view note" button. Here the user can see the notes full content and edit the conent if they want to.

![viewNoteView](/assets\release3_viewNoteView.png)

---
## How to run the app

``` bash
#navigate to the note-project directory:
% cd cookbook-project

# maven install
%mvn clean install # -DskipTests if you want to skip the tests
#note:
# spring boot server can not be running when using mvn install without -DskipTests tag
# this will cause the integration test to fail because
# localhost:3000 is already in use when it tries to start the server

# naviage to the ui directory
% cd ui

# run the app
% mvn javafx:run

```
---




