STUDENT MARK MANAGEMENT SYSTEM - ECLIPSE / MAVEN

Project details
---------------
Project: studentmarkmanagement
Group: com.student
Base package: com.student.studentmarkmanagement
Java: 17
Build: Maven
Spring Boot: 3.4.5

Included structure
------------------
src/main/java/com/student/studentmarkmanagement/
  StudentmarkmanagementApplication.java
  controller/MarkController.java
  dto/StudentMarkDTO.java
  entity/StudentMark.java
  repository/MarkRepository.java
  service/MarkService.java
  service/MarkServiceImpl.java
src/main/resources/application.properties

Before running
--------------
1. Install/use JDK 17.
2. Make sure Eclipse has Maven support (Eclipse IDE for Enterprise Java and Web Developers
   or Eclipse with m2e). Spring Tools is helpful but Spring Boot does not need a separate
   standalone installation.
3. Install and start MySQL.
4. Open src/main/resources/application.properties and replace CHANGE_ME with your
   actual MySQL root password. Create the database student_mark_db if needed.
5. In Eclipse: File > Import > Maven > Existing Maven Projects.
   Select the extracted studentmarkmanagement folder and Finish.
6. Right-click the project > Maven > Update Project... > check Force Update of
   Snapshots/Releases > OK. Wait for dependencies to download.
7. Right-click StudentmarkmanagementApplication.java > Run As > Java Application
   (or Spring Boot App if Spring Tools is installed).

REST endpoints
--------------
POST   http://localhost:8080/api/marks
GET    http://localhost:8080/api/marks
GET    http://localhost:8080/api/marks/{id}
PUT    http://localhost:8080/api/marks/{id}
DELETE http://localhost:8080/api/marks/{id}

Example JSON for POST
---------------------
{
  "studentId": "S101",
  "studentName": "Anu",
  "subject": "Java",
  "marks": 85,
  "examDate": "2026-11-30"
}

Important
---------
This is a clean, complete Maven backend starter based on the project details available
(group/package names and DTO fields). The MySQL password is intentionally a placeholder.
Your teacher's exact additional requirements were not visible in the screenshot, so compare
the included classes/endpoints with the teacher's instructions before submission.

