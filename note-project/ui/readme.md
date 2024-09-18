# Notes app

The ui module is responsible for the application's user interface. It contains the [App.java](note-project/ui/src/main/java/note/ui/App.java) and the [NoteAppController.java](note-project/ui/src/main/java/note/ui/NoteAppController.java) classes, the controller links the internal logic to the user interface. App is responsible for launching the app. The module also contains the [FXML file](note-project/ui/src/main/resources/note/ui/mainview.fxml) , located in the resources folder.

Tests for the classes in UI is located inside the test folder.

## **_Description_**
This is a notes application where the user is able to type in text in an input field and have it displayed on screen, as well as stored in a file locally on the computer. You can also see previous notes stored by the app.

## **_How to run the app_**

```bash
# navigate to the modeules-template directory:
% cd note-project

# maven install:
% mvn clean install # -DskipTests if you want to skip the tests
# note: 

# navigate to the ui directory:
% cd ui

# run the app
% mvn javafx:run
```
---


## **_User stories_**

- As a student I should be able to write down my notes and have it stored in a file, so that I can come back and look at my notes later