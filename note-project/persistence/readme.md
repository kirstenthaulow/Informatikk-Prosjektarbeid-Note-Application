# Persistence

The persistence module i responsible for managing the storage and retrieval of notes in JSON format. It contains the [NoteHandler.java](/note-project/persistence/src/main/java/note/persistence/NoteHandler.java), which handles reading from and writing to JSOn files. This module ensures that notes are persisted between sessions by saving and loading data to and from local files. Notes are now stored as a list of objects, making it easier to manage and retrieve them.

## Persistence Structure

```bash
src/
  └── main/
      └── java/
          └── note/
              └── persistence/
                  ├── NoteHandler.java
                  └── module-info.java
  └── test/
      └── java/
          └── note/
              └── persistence/
                  ├── NoteHandlerTest.java
```
---

### NoteHandler.java
The [NoteHandler](/note-project/persistence/src/main/java/note/persistence/NoteHandler.java) class provides functionality for: 
- ##### Saving notes: ##### 
  Notes are stored as a list of JSON objects, where each note contains fields such as title and content. The writeToJson() method ensures that new notes are added to the list or existing notes are updated based on the title. This method checks for file existence and handles cases where the file is missing.

- ##### Reading Notes: #####
  The readAllNotesFromJson() method reads all stored notes from a JSON file and returns them as a list of Note objects. If no notes are found, it returns an empty list and provdes feedback.

- ##### Deleting Notes: 
  The deleteNoteFromJson() method removed a note based on its title. If note is found, its deleted and the updated list is saved back into the JSON file. 

- ##### File Handling: #####
  The class manages reading from and writing to the JSON file while handling potential errors like missing files or reading issues. 

---

### Testing
The test class [NoteHandlerTest](/note-project/persistence/src/test/java/note/persistence/NoteHandlerTest.java), focuses on verifying the functionality of the NoteHandler class, which is responsible for reading from and writing to a JSON file. The tests cover the following:

1. ##### Writing to JSON (testWriteToJson): 
   Ensures that multiple notes are correctly written to a JSON file and validates that the titles and content of the notes match the expected values after being saved.

2. ##### Reading from JSON (testReadAllNotesFromJson): 
   Confirms that notes can be accurately read from a JSON file and that the correct number of notes is returned.

3. ##### Handling Non-Existent Files (nonExistentFileTest): 
   Tests the behavior of reading from a non-existent JSON file, ensuring that an empty, non-null list of notes is returned without errors.