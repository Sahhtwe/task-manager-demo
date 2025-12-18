# Task Manager Demo – Rapport (Projet 2)

## 1) Présentation
- Nom: `task-manager-demo`
- Stack: Java 17, Maven, JUnit 5, JaCoCo, SonarQube
- But: rejouer le TP sur un 2e projet, comparer avant/après.

## 2) Commandes
```powershell
mvn clean verify
mvn sonar:sonar -Dsonar.projectKey=TaskManagerDemo -Dsonar.host.url=http://localhost:9000 -Dsonar.token=**** -Dsonar.scm.disabled=true
```

## 3) AVANT
- Overview: ![01-overview-before](screenshots/01-overview-before.png)
- Issues (New Code): ![02-issues-before](screenshots/02-issues-before.png)
- Coverage: ![03-coverage-before](screenshots/03-coverage-before.png)

## 4) Corrections
- Logger (plus de System.out): [src/main/java/com/example/task/App.java](../src/main/java/com/example/task/App.java)
- Encapsulation + immuabilité: [TaskList.java](../src/main/java/com/example/task/TaskList.java)
- Attributs privés immuables: [Task.java](../src/main/java/com/example/task/Task.java)

## 5) APRÈS
- Overview: ![04-overview-after](screenshots/04-overview-after.png)
- Issues (New Code) = 0: ![05-issues-after](screenshots/05-issues-after.png)
- Coverage: ![06-coverage-after](screenshots/06-coverage-after.png)

## 6) Quality Gate
- Capture: ![07-quality-gate](screenshots/07-quality-gate.png)
