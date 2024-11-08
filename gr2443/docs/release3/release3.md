# Release 3
In the third release, our team has focused on refining and expanding the note-taking application to bring it closer to our orifinal vision. Our primary goals where to establish a REST API for remote note management. Additionally, we improved the user interface to provide a more seamless and engaging experience.

We have introduced several new features in this latest update. Firstly, the user can now delete and edit their previous created notes. We have also updated the interface of the app to make it look more appealing and with buttons that have a clear contrast with the background.

The biggest change in this release is the introduction of the REST API. We have implemented a REST API using Spring Boot, allowing remote access to all note management functionalities. This API includes endpoints for creating, updating and deleting notes. The UI is now configured for interaction with a REST-appi. For more details on the API go [here](/note-project\rest\README.md).

---

## Main changes: 

#### 1. REST API integration
A rest module have been added. The module is responsible for providing remote acces to note management functions instead of the local management in the note handler. Key endpoints include
- ##### GET: 
  retrieves all notes
- ##### POST: 
  creates a new note
- ##### PUT:
  updates an existing note with a specified ID, in this case it is the title
- ##### DELETE:
  deletes a note based on its ID, also in this case, the notes title.

#### 2. New Functions for Note Management
With this release, we have made it possible for user to delete and edit notes themselves.
- ##### Edit Note:
  The user can select the wanted note in the note list view. Then press the "view note" button. Here the user can type the new changes directly in the content view. By pressing "edit note" the changes will be saved.
- ##### Delete Note: 
  The user can select the wanted note in the note list view. The note selectdd before pressing the "delete note" button will ehn be deleted from the notes app.'

#### 3. Updated User Interface
The user interface has been updated. It has a more modern look with clearer contrasts between the buttons and the background which makes it more pleasent to navigate.

---

## New classes and methods
#### Classes:
- ##### [NoteController.java](/note-project\rest\src\main\java\note\rest\NoteController.java)
- ##### [NoteService.java](/note-project\rest\src\main\java\note\rest\NoteService.java)
- ##### [RestServerApplication.java](/note-project\rest\src\main\java\note\rest\RestServerApplication.java)

More detailed information about each class [here](/note-project\rest\README.md)

#### Methods
This is an overview over new methods in classes that already existed in release 2.
- ##### deleteNote()
  New method added in the AllNotesController that creates the new ability to delete notes.
- ##### editNote()
  New method added in the ViewNoteController that makes it possible to now edit previous notes.

---

## Task management
In release 3, there were to clear parts: Developing the REST-API and enhancing the application with additional features based on user stories.

We have c
---
## Methods for code quality


---
## Tests

---
## Using Gitlab as management and workflow tool

---
## New classes and methods in release 3

---
## user interfad
