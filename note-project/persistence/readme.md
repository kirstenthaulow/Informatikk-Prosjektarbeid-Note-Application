# persistence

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
The persistence module should have associated tests to ensure the functionality of reading and writing notes works as expected. The tests are recommended to ble placed inside the test folder.