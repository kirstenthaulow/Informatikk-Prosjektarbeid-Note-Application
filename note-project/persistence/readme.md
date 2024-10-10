# Persistence

The persistance module i sresposible for managing the storage and retrieval of notes in JSON format. It contains the [NoteHandler.java](persistance/src/main/java/note/persistance/NoteHandler.java), which handles reading from and writing to JSOn files. This module ensures that notes are persisted between sessions by saving and loading data to and from local files. 

### NoteHandler.java
The [NoteHandler](persistance/src/main/java/note/persistance/NoteHandler.java) class provides functionality for: 
- ##### Saving notes: ##### 
  Notes are stored as key-value pairs in a JSON file. Each note is assigned a unique ID based on current timestamp. The writetojson() metho method ensrues that notes are written to the specified file.
- ##### Reading Notes: #####
  The readAllNotesFromJson() method reads all stored notes from a JSON file and returns them in a readable format. If no notes are found, it informs the user that no notes are available. 
- ##### File Handling: #####
  The class manages reading from and writing to the JSON file while handling potential errors like missing files or reading issues. 
  
### Testing
his test class, NoteHandlerTest, focuses on verifying the functionality of the NoteHandler class, which is responsible for reading from and writing to a JSON file. The tests cover the following:

1. ##### Writing to JSON (testWriteToJson): 
   Ensures that multiple notes are correctly written to a JSON file and validates that the titles and content of the notes match the expected values after being saved.

2. ##### Reading from JSON (testReadAllNotesFromJson): 
   Confirms that notes can be accurately read from a JSON file and that the correct number of notes is returned.

3. ##### Handling Non-Existent Files (nonExistentFileTest): 
   Tests the behavior of reading from a non-existent JSON file, ensuring that an empty, non-null list of notes is returned without errors.