# Rest API
The REST API module is responsible for handling the data for the application. This is where we start the Springboot application that hosts the API endpoint where we get data from and send data to when we need to store notes. Previously, the persistence module was used for storing data in a json file, but now everything is handled by the Springboot application. The data is still stored in a json file in the repository, but the data handling is managed in this module instead.

## How to run the Springboot server to access the REST API

```bash
cd rest

mvn spring-boot:run
```

The first time this is run it will download the necessary packages, and the start up the server on port 8080 on your localhost. This server needs to be running for the application to work. The API endpoint will be located at http://localhost:8080/note-project/notes

## Rest Structure

```bash
src/
  └── main/
      └── java/
          └── note/
              └── rest/
                  ├── NoteController.java
                  ├── NoteService.java
                  ├── RestServerApplication.java
                  └── module-info.java
  └── test/
      └── java/
          └── note/
              └── rest/
                  ├── NoteControllerTest.java
                  ├── NoteServiceTest.java
                  └── RestServerApplicationTest.java
      └── resources/
          └── Application.properties          
```
---

## Controller and service

The [NoteService](/note-project/rest/src/main/java/note/rest/NoteService.java) provides functionality for manipulating data:

- ##### Saving notes: ##### 
  Notes are stored as a list of JSON objects, where each note contains the fields "title" and "content". The saveNote() method ensures that new notes are added to the list. This method checks for file existence and handles cases where the file already exists. The response for this api call should look like this:
  ```bash
  {
    "title": "Test Title",
    "content": "Some content"
  }
    ``` 

- ##### Reading notes: #####
  The getAllNotes() method reads all stored notes from a JSON file and returns them as a list of Note objects. If no notes are found, it returns an empty list. There is also a method for getting a specified note, getNoteByTitle(), which is used for opening a note to read it. The response for this api call should look like this
  ```bash
  [
    {
    "title": "Test Title",
    "content": "Some content"
    },
    {
    "title": "Test Title 2",
    "content": "Some other content"
    }
  ]
    ``` 

- ##### Updating notes: #####
  The updateNoteByTitle() uses the getAllNotes() and finds the one that matches the given note title. It then updates the "content" field of the note with new content provided by the user.

- ##### Deleting Notes: 
  The deleteNoteByTitle() method removed a note based on its title. If note is found, its deleted and the updated list is saved back into the JSON file. 

- ##### File Handling: #####
  The class manages reading from and writing to the JSON file while handling potential errors like missing files or reading issues. 


The [NoteController](/note-project/rest/src/main/java/note/rest/NoteController.java) ensures a connection between the methods in note service and the API. The controller creates an instance of the service class and performs the methods described above.

The [RestServerApplication](/note-project/rest/src/main/java/note/rest/RestServerApplication.java) simply starts the Springboot application.

---

## Testing

### Tests for the NoteController

#### testGetAllNotes:

- Verifies retrieval of all notes.
Sends a GET request to /note-project/notes and checks that the response contains three notes with the correct titles.

#### testCreateNote:

- Tests creation of a new note and handling of duplicate notes.
Sends a POST request to /note-project/notes with a duplicate note and expects a 409 Conflict status. Verifies that the note count remains the same.

#### testDeleteNote:

- Tests deletion of a note and handling of non-existent notes.
Sends a DELETE request to /note-project/notes/title/Workout Plan and checks that the note is deleted. Also sends a DELETE request for a non-existent note and expects a 404 Not Found status.

#### testUpdateNote:

- Verifies updating an existing note.
Sends a PUT request to /note-project/notes/title/Shopping List with updated content and checks that the note's content is updated correctly.

#### testGetNoteByTitle:

- Tests retrieval of a note by its title.
Sends a GET request to /note-project/notes/title/Recipe and checks that the note's title and content are correct.

### Tests for the NoteService

#### testGetAllNotes_EmptyFile:

- Verifies that the list of notes is empty when the file is new.
Asserts that the list of notes is empty.

#### testSaveNote:

- Tests saving a new note and handling of duplicate notes.
Saves a note and verifies that it is added. Attempts to save the same note again and verifies that it fails.

#### testGetNoteByTitle_Found:

- Verifies retrieval of a note by its title when it exists.
Saves a note and retrieves it by title. Asserts that the note is found and the title matches.

#### testGetNoteByTitle_NotFound:

- Verifies retrieval of a note by its title when it does not exist.
Attempts to retrieve a non-existent note by title. Asserts that the note is not found.

#### testUpdateNoteByTitle:

- Verifies updating an existing note by its title.
Saves a note, updates its title and content, and verifies that the updated note is found with the new title and content.

#### testDeleteNoteByTitle:

- Verifies deletion of a note by its title.
Saves a note, deletes it by title, and verifies that the note is deleted and cannot be found.

### Tests for RestServerApplication

- This test class is designed to test the main method of the RestServerApplication class in a Spring Boot application. The test ensures that the application context loads correctly. We have also meade sure that the test server starts on another port than the main server, so that the test can be run while the main server is up, without any conflicts. This is defined in the application properties under resources.