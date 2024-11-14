# core

The core module is responsible for the logic of the Noteapp. It contains the [Note.java](/note-project/core/src/main/java/note/core/Note.java), which stores a note's title, content, and timestamp. It updates the timestamp whenever the title or content is modified. The module also contains the class [NoteList.java](/note-project/core/src/main/java/note/core/NoteList.java), which manages a collection of Note objects. It supports adding, removing, and retrieving notes, while ensuring no duplicates. Additionally, it allows filtering notes by a search term within their content.

## Core Structure

```bash
src/
  └── main/
      └── java/
          └── note/
              └── core/
                  ├── Note.java
                  ├── NoteList.java
                  └── serializers/
                      └── NoteTypeAdapter.java
                  └── module-info.java
  └── test/
      └── java/
          └── note/
              └── core/
                  ├── NoteListTest.java
                  └── NoteTest.java
```
---

### Note.java
The [Note](/note-project/core/src/main/java/note/core/Note.java) class represents individual notes
- ##### Title: 
  stores the title of the note
- ##### Content: 
  stores the content/body of the note


### NoteList.java
The [NoteList](/note-project/core/src/main/java/note/core/NoteList.java) class manages a collection of notes:
- ##### Adding Notes: 
  allows adding notes to the list, preventing duplicates
- ##### Removing Notes: 
  Supports removing notes, ensuring the note exists before removal. 
- ##### Retireving Notes: 
  Retrieves the full list of notes. 
- ##### Filtering Notes: 
  FIlters the list of notes by search term within the note content, with case-sensitive matching. 

### NoteTypeAdaptor.java
The [NoteTypeAdaptor](/note-project/core/src/main/java/note/serializers/NoteTypeAdapter.java) class is a custom serializer and deserializer for the Note class using the Gson library. This adapter ensures that Note objects are correctly converted to and from JSON.
- ##### Serialization
  Converts a Note object into a JSON object. It writes two fields: title and content. 
- ##### Deserialization
  Reads a JSON object and reconstructs it into a Note object by extracting title and content fields. 

---

## Testing

### NoteListTest
This test class validates the functionality of the NoteList class, which manages a collection of Note objects. The tests ensure the following:

##### Adding Notes (testAddNote): 
Verifies that a note can be successfully added to the list, prevents duplicate entries, and throws an exception when attempting to add a null note.

##### Removing Notes (testRemoveNote): 
Confirms that notes can be removed from the list, and that attempting to remove a non-existent note throws an exception.

##### Filtering Notes (testFilterNotes): 
Tests the filtering functionality, ensuring that notes containing specific keywords in their content are correctly returned by the filter. It checks various cases with different keywords, including no matches.

### NoteTest
This test class focuses on validating the core behavior of individual Note objects. The tests ensure the following:

##### Setting Title (testSetTitle): 
Ensures that the note's title can be updated and that the new title is correctly set.

##### Setting Content (testSetContent): 
Confirms that the note's content can be updated and verifies that the new content is saved properly.

