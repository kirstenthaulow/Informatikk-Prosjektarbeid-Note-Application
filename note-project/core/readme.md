# core

The core module is responsible for the logic of the Noteapp. It contains the [Note.java](note-project/core/src/main/java/note/core/Note.java), which stores a note's title, content, and timestamp. It updates the timestamp whenever the title or content is modified. The module also contains the class [NoteList.java](note-project/core/src/main/java/note/core/NoteList.java), which manages a collection of Note objects. It supports adding, removing, and retrieving notes, while ensuring no duplicates. Additionally, it allows filtering notes by a search term within their content.

## Note.java
The [Note](note-project/core/src/main/java/note/core/Note.java) class represents individual notes
- ##### Title: 
  stores the title of the note
- ##### Content: 
  stores the content/body of the note
- ##### Timestamp: 
  Automatically updates the current time when either the title or content is modified.

## NoteList.java
The [NoteList](note-project/core/src/main/java/note/core/NoteList.java) class manages a collection of notes:
- ##### Adding Notes: 
  allows adding notes to the list, preventing duplicates
- ##### Removing Notes: 
  Supports removing notes, ensuring the note exists before removal. 
- ##### Retireving Notes: 
  Retrieves the full list of notes. 
- ##### Filtering Notes: 
  FIlters the list of notes by search term within the note content, with case-sensitive matching. 
  
## Testing

The module also contains tests for all the classes, located inside the test folder. Including -- and --. //legg til mer her når vi har laget testene. 
