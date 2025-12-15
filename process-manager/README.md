# Artwork Process Manager

A Production-Grade Spring Boot Workflow Application for managing Artwork Change Requests in a manufacturing environment.

## 🚀 Project Overview
This application automates the lifecycle of an artwork change:
1.  **Initiation:** Sales teams flag items requiring changes.
2.  **Input:** Users submit change details, versions, and artwork files.
3.  **Workflow:** A multi-level approval chain (Design -> QA -> Management) is auto-generated.
4.  **Action:** Users approve, return, or complete tasks via personal dashboards.
5.  **Closure:** Approved artwork is automatically moved to the Master Library.

## 🛠 Tech Stack
* **Backend:** Java 17+, Spring Boot 3.x
* **Database:** MySQL 8.0
* **Frontend:** Thymeleaf, HTML5, CSS3
* **ORM:** Spring Data JPA / Hibernate
* **Build Tool:** Maven

---

## ⚙️ Setup & Configuration

### 1. Database Setup
Ensure your MySQL database (`aw`) exists. Run the following SQL scripts to populate the **Master Data** required for the workflow engine to function.

'''sql
-- 1. Create Approval Levels (The Chain)
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L1', 'Design Team', 'designer');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L2', 'Quality Assurance', 'qa_user');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L3', 'Plant Head', 'manager');

-- 2. Create Checklist Questions (The To-Do List)
-- For Designer (Level 1)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the logo position correct?', 1);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Are fonts converted to curves?', 1);

-- For QA (Level 2)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the barcode scannable?', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Check warning text spelling', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Verify color pantone codes', 2);

-- For Manager (Level 3)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Final commercial approval', 3);


Here is your complete **`README.md`** file.

You can save this file in the root folder of your project (where `pom.xml` is located). It documents everything we have built, how to set up the database, and how to test the full workflow.

````markdown
# Artwork Process Manager

A Production-Grade Spring Boot Workflow Application for managing Artwork Change Requests in a manufacturing environment.

## 🚀 Project Overview
This application automates the lifecycle of an artwork change:
1.  **Initiation:** Sales teams flag items requiring changes.
2.  **Input:** Users submit change details, versions, and artwork files.
3.  **Workflow:** A multi-level approval chain (Design -> QA -> Management) is auto-generated.
4.  **Action:** Users approve, return, or complete tasks via personal dashboards.
5.  **Closure:** Approved artwork is automatically moved to the Master Library.

## 🛠 Tech Stack
* **Backend:** Java 17+, Spring Boot 3.x
* **Database:** MySQL 8.0
* **Frontend:** Thymeleaf, HTML5, CSS3
* **ORM:** Spring Data JPA / Hibernate
* **Build Tool:** Maven

---

## ⚙️ Setup & Configuration

### 1. Database Setup
Ensure your MySQL database (`aw`) exists. Run the following SQL scripts to populate the **Master Data** required for the workflow engine to function.

```sql
-- 1. Create Approval Levels (The Chain)
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L1', 'Design Team', 'designer');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L2', 'Quality Assurance', 'qa_user');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L3', 'Plant Head', 'manager');

-- 2. Create Checklist Questions (The To-Do List)
-- For Designer (Level 1)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the logo position correct?', 1);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Are fonts converted to curves?', 1);

-- For QA (Level 2)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the barcode scannable?', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Check warning text spelling', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Verify color pantone codes', 2);

-- For Manager (Level 3)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Final commercial approval', 3);
'''

### 2\. Application Properties

Ensure your `src/main/resources/application.properties` matches this configuration:

```properties
server.port=8080

# Database Connection (Update username/password)
spring.datasource.url=jdbc:mysql://localhost:3306/aw?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&zeroDateTimeBehavior=CONVERT_TO_NULL
spring.datasource.username=root
spring.datasource.password=your_password

# JPA Settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

-----

## 🏃‍♂️ How to Run

1.  Open the project in **IntelliJ IDEA** or **Eclipse**.
2.  Navigate to `src/main/java/com/artwork/processmanager/ProcessManagerApplication.java`.
3.  Right-click and select **Run**.
4.  Wait for `Tomcat started on port(s): 8080` in the console.

-----

## 🧪 End-to-End Testing Guide

Follow this script to test the complete lifecycle of the application.

### Phase 1: Initiation

1.  Go to: [http://localhost:8080/artwork/initiation](https://www.google.com/search?q=http://localhost:8080/artwork/initiation)
2.  Find an item with **Status 1** (Open).
3.  Click **"Initiate Artwork"**.
    * *Result:* Status changes to **Under Revision (3)**.
4.  Click the cyan button **"Generate Process"**.

### Phase 2: Input & File Upload

1.  Fill out the form:
    * **Version:** `v1.0`
    * **Description:** `New Summer Logo`
    * **Requested By:** `Admin`
    * **File:** Upload any image or PDF.
2.  Click **"Save & Generate Process"**.
    * *Result:* Redirects to list. Workflow is created in background.

### Phase 3: The Approval Chain (Simulation)

**Step 3.1: Level 1 (Designer)**

1.  Log in: [http://localhost:8080/dashboard?user=designer](https://www.google.com/search?q=http://localhost:8080/dashboard%3Fuser%3Ddesigner)
2.  Click **"Open Task"**.
3.  Click the blue **Attachment Link** to download/view the file.
4.  Tick the **Checkboxes**.
5.  Enter Remark: `Design complete`.
6.  Click **"Approve & Forward"**.

**Step 3.2: Level 2 (QA)**

1.  Log in: [http://localhost:8080/dashboard?user=qa\_user](https://www.google.com/search?q=http://localhost:8080/dashboard%3Fuser%3Dqa_user)
2.  *Notice:* The task has now appeared here (it was hidden before L1 approved).
3.  Click **"Open Task"** -\> Tick Checkboxes -\> **Approve**.

**Step 3.3: Level 3 (Manager - Final)**

1.  Log in: [http://localhost:8080/dashboard?user=manager](https://www.google.com/search?q=http://localhost:8080/dashboard%3Fuser%3Dmanager)
2.  Click **"Open Task"** -\> **Approve**.

### Phase 4: Final Verification

1.  Go back to the Main List: [http://localhost:8080/artwork/initiation](https://www.google.com/search?q=http://localhost:8080/artwork/initiation)
2.  The item row should now show: **"Approved"** (Status 5).
3.  The "Generate Process" button should be replaced by **"Completed"**.
4.  **Database Check:** The table `awpm` should contain the binary data of the file you uploaded.

-----

## 🔄 Status Codes Reference

* **1:** Open / Pending Action
* **3:** Under Revision (Process Initiated)
* **5:** Approved / Completed
* **6:** Returned (Sent back to previous user)

-----

## 🐞 Troubleshooting

* **Error: "Zero date value prohibited"**: Ensure your JDBC URL in `application.properties` has `&zeroDateTimeBehavior=CONVERT_TO_NULL`.
* **Error: "Column Remarks cannot be null"**: Ensure `AwpmchangeService.java` sets `task.setRemark("")` before saving.
* **Dashboard is empty**: Check `awpmchangedt` table. If `Status` is `0`, it means the previous level hasn't approved yet. If `Status` is `1`, ensure the URL `?user=X` matches the `UserId` in the database exactly.

<!-- end list -->

```
```
