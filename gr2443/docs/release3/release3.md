# Release 3
In the third release, our team has focused on refining and expanding the note-taking application to bring it closer to our orifinal vision. Our primary goals where to establish a REST API for remote note management. Additionally, we improved the user interface to provide a more seamless and engaging experience.

We have introduced several new features in this latest update. Firstly, the user can now delete and edit their previous created notes. We have also updated the interface of the app to make it look more appealing and with buttons that have a clear contrast with the background.

The biggest change in this release is the introduction of the REST API. We have implemented a REST API using Spring Boot, allowing remote access to all note management functionalities. This API includes endpoints for creating, updating and deleting notes. The UI is now configured for interaction with a REST-appi. For more details on the API go [here](/note-project/rest/README.md).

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
- ##### [NoteController.java](/note-project/rest/src/main/java/note/rest/NoteController.java)
- ##### [NoteService.java](/note-project/rest/src/main/java/note/rest/NoteService.java)
- ##### [RestServerApplication.java](/note-project/rest/src/main/java/note/rest/RestServerApplication.java)

More detailed information about each class [here](/note-project/rest/README.md)

#### Methods
This is an overview over new methods in classes that already existed in release 2.
- ##### deleteNote()
  New method added in the AllNotesController that creates the new ability to delete notes.
- ##### editNote()
  New method added in the ViewNoteController that makes it possible to now edit previous notes.

---

## Release 3 user interface


## Tests
- Unit tests i every module to ensure
  that the layers function correctly.

- Test coverage is verified using JaCoCo
  to ensure the app's modules are well-tested. More information about how to find JaCoCo reports can be found [here](/note-project\readme.md).

## Methods for code quality

Through the project we have used Checkstyle and Spotbugs to maintain a hight code quality within our project. The use of checkstyle, along with JavaDoc comments, has significantly enhanced the readability of the code.

Checkstyle is a tool for enforcing coding stanards and helps maintain best practice. We have used it to maintain a consistent style of code, improve readability and detect potential issues. A few examples of things we have checked for are indentation, line length and parameter and method names. All the checks can be seen in the checkstyle.xml-file in the config-folder.

Spotbugs is a tool we have used for analyzing potential bugs, performance issues, and security vulnerabilities. An example of a bug we got that we fixed was a warning for dodgy code because of not specifying an encoding. This gave us the opportunity to discover and fix this error and better our code.

Lastly we have used JavaDocs to document the classes and methods, so readability and understandability will be better understandable for others.



## Team Management

In release 3, we structured our development process by breaking down tasks into individual issues, withe ach team member taking primary responsibility for sepcific issues. However, we didnt establish any "strict" boundaries between REST API and functionality developement between group members. Instead we maintained a close collaboration accross all areas. 

Pair programming was used selectivly, depending on the task. Task assignment was primarly based on each persons interests and knowledge, leading to a natural divison of work woithout the need for random assignments methods. 

We tracked our tasks through weekly documentation that outlined each members assignments. Our team met two to three times a week on average to work together and set goals for upcoming week. While this apporeach worked well, we recognized that some of our goals could have been a bit more specific, as they sometimes was a bit too broad and felt hard to overcome at times. 

Decisions regarding the applications direction were made during the regular mettings, where we discussed plans and agreed ont the next step. We did not find this problematic in any way. 

Throughout the project, we did fave som unexpected challenges, primarily around coordinating schedules that suited everyone. We used when2meet reguraly to find times that worked for the entire team. Additionally, understanding the requirements was sometimes challenging, and we frequently had to consult with out acadameic advisor to clarify these and ensure we met the ecpected standards.

### Using GitLab as Tool For Workflow

In this project the team has learned a lot about using GitLab as a tool for team development. At the start few of us had any experience with GitLab. Out limited experience did make it hard for us in the start to understand how things worked and were supposed to do. But over time we felt that it got easier.

By the time we were done with Release 2 we had learned about issues, branching and the use of approval from the other on the team. We began working in seperate branches, moving away from the reliance on the master branch. This shift were a big help for us.

As we continued working on we started using even more of the funtionalities in GitLab. We started using milestines and labels. We also started using a standarized commit message format called "conventional commits". We continued using this approach through release 2 and 3.

---

