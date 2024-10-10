# Documentation for release 2

In Release 2, the note-taking application has been modularized and extended with a full three-layer architecture. This release focuses on implementing new application features  and adding persistence to the file system using JSON. Key improvements include implementation of the persistence layer, and enhanced testing for better coverage and new features to the notes app. 


## Main Changes:

#### 1. New Persistence Layer
We added a persistence module and moved the NoteHandler.java from the core to this layer. The app uses JSON for saving and loading notes to a local file. The key methods in this layer are:
- ##### writeToJson(): 
  Saves note data to a JSON file, assigning each note a unique ID based on the current timestamp.
- ##### readAllNotesFromJson(): 
  Loads all saved notes from the JSON file and returns them in a readable format.

#### 2. Testing and Code Quality

- Unit tests have been added to ensure
  that the layers function correctly.
- Test coverage is verified using JaCoCo
  to ensure the app's core logic and persistence mechanisms are well-tested.
- Code quality checks are in place using
  Maven plugins such as Checkstyle and SpotBugs, ensuring that the code follows best practices and is free of common issues.

#### 3. User Interface
- The user interface has been updated to allow users to create, view, and manage notes efficiently.
- New views have been added for switching between different screens (note creation and viewing all saved notes).

###### Release 2 new user interface, List view of all notes:
![alt text](<Skjermbilde 2024-10-10 224839.png>)
![alt text](image-1.png)

---

### Overview of New Classes
Here is an overview of the new classes added in this release:

#### Persistence Module
- ##### NoteHandler.java: 
  Manages reading and
  writing notes to a JSON file.
#### Core Module
- ##### NoteList.java: 
  Handles the collection
  of notes, with functionality for adding, removing, and filtering.

---
### File Format for User Data
The data is stored in a JSON file, where each note is represented by a key-value pair:

```bash
{
  "noteId1": {
    "title": "Note Title",
    "content": "Note Content",
    "timeStamp": "2024-10-09 12:30"
  },
  "noteId2": {
    "title": "Another Note",
    "content": "More content",
    "timeStamp": "2024-10-09 14:45"
  }
}
```

Each note is assigned a unique ID based on the timestamp when it was created.


---
### Testing and Coverage
The following tools are used for testing and quality assurance:

- ##### JUnit: 
  To test individual units of functionality, including core logic
  and persistence.
- ##### JaCoCo:
  To measure code coverage and ensure that tests cover a
  substantial portion of the codebase.
- ##### Checkstyle: 
  To enforce coding standards and style guidelines.
- ##### SpotBugs: 
  To detect potential bugs and code quality issues.
#### Coverage Report:
- Core Module: 81% instruction coverage and 100% branch coverage
- Persistence Module: 89% instruction coverage and 80% branch coverage
- UI Module: 79% instruction coverage and 30% branch coverage 
---
### Documentation, Branching and Workflow
- Documentation has been updated for all
  modules, and a detailed description of the architecture is included.
- Branching is used to organize
  development work. Each issue is addressed in its own branch, and features are merged into the main branch once they are completed.
- Pair programming is documented in
  commit messages, using the Co-authored-by: footer to track contributions from different team members.
---
### How to Run the Application

```bash
# navigate to the directory:
% cd note-project

# maven install:
% mvn clean install # -DskipTests if you want to skip the tests
# note: 

# navigate to the ui directory:
% cd ui

# run the app
% mvn javafx:run
```