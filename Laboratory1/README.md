# Laboratory 1

## Team Members
- Juan Guillermo Leguizamón Rodríguez 
- Miguel Botero Aulestia

## Challenge 1 - Welcome Message

### Evidence
![Challenge evidence](images/challenge1.png)

### Description
To solve this challenge, we implemented three classes: the first one is the Challenge1 class, which has a main method that creates a List<Student> object called students with all the necessary data, creates a WelcomeMessage object (with the same name) that receives the student list, and finally executes the printMessage method to show the output.

The second class is Student, which stores the student's name, email, age, and semester. To access this information, we use the getter methods built into the class.

The last class is called WelcomeMessage. As mentioned before, this class receives a List<Student> object, and to print the output we implemented the printMessage method. This method uses a stream, and with the help of map() and a lambda expression, we extract the information from each Student object in the list, using the getters from the Student class to concatenate each student's data. To join the first and second student's information into a single message, we use collect() together with Collectors.joining(), separating them with a line break (\n).

Regarding the division of work, we decided to split the six challenges into two groups of three: Juan Guillermo solved the first three challenges, and Miguel solved the other three.

Since this was the first push to the repository, we didn't encounter any merge conflicts.


- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Challenge 2 - Parallel Commit Race

### Evidence
<!-- ![Challenge evidence](images/challenge2.png) -->

### Description
Briefly explain:
- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Challenge 3 - The Mysterious Echo

### Evidence
<!-- ![Challenge evidence](images/challenge3.png) -->

### Description
Briefly explain:
- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Challenge 4 - The Treasure of Duplicate Keys

### Evidence
<!-- ![Challenge evidence](images/challenge4.png) -->

### Description
Briefly explain:
- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Challenge 5 - Battle of Sets

### Evidence
<!-- ![Challenge evidence](images/challenge5.png) -->

### Description
Briefly explain:
- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Challenge 6 - The Decision Machine

### Evidence
<!-- ![Challenge evidence](images/challenge6.png) -->

### Description
Briefly explain:
- What was implemented.
- How the work was divided.
- Which Git operations were used.
- Which conflicts appeared.
- How the conflicts were resolved.

## Conceptual Questionnaire

### 1. What is the difference between `git merge` and `git rebase`?

Respuesta aquí...

### 2. What happens when two branches modify the same line of a file?

Respuesta aquí...

### 3. How can you display the branch and merge history graphically in the terminal?

Respuesta aquí...

### 4. What is the difference between a commit and a push?

Respuesta aquí...

### 5. What are `git stash` and `git stash pop` used for?

Respuesta aquí...

### 6. What is the difference between `HashMap` and `Hashtable`?

Respuesta aquí...

### 7. What advantages does `Collectors.toMap()` provide over a traditional loop?

Respuesta aquí...

### 8. When using `stream().map()` on a list of objects, what type of operation is being performed?

Respuesta aquí...

### 9. What does `stream().filter()` do, and what does it return?

Respuesta aquí...

### 10. Describe the steps required to create a new feature branch from `develop`.

Respuesta aquí...

### 11. What is the difference between `git branch` and `git checkout -b`?

Respuesta aquí...

### 12. Why should new functionality be developed in `feature/*` branches instead of directly in `main`?

Respuesta aquí...