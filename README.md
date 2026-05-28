Lost and Found Management System
A simple desktop application built using Java and MySQL to help manage lost and found items in a school or organization.
Features
	•	Dashboard for viewing item statistics
	•	Add and manage lost or found items
	•	Process item claims
	•	Search items and claim records
	•	Automatic status updates for claimed items
	•	
Tech Stack
	•	Java (JDK 17+)
	•	Java Swing / AWT
	•	MySQL
	•	Apache NetBeans

Class Design / UML-style Diagram

        classDiagram
    class DBConnection {
        +getConnection() Connection
    }
    class LoginFrame {
        -txtUsername JTextField
        -txtPassword JPasswordField
        +btnCheckLogin()
    }
    class DashboardFrame {
        -lblTitle JLabel
        +applyCustomDesign()
    }
    class ProcessClaimsFrame {
        -tblClaims JTable
        -cmbItems JComboBox
        +populateComboBoxes()
        +refreshClaimsTable()
    }
    
    LoginFrame --> DashboardFrame : opens
    DashboardFrame --> ProcessClaimsFrame : opens
    ProcessClaimsFrame --> DBConnection : queries

Setup
	1	Clone the repository:
	2	Open the project in Apache NetBeans.
	3	Create a database named lost_and_found_db in phpMyAdmin.
	4	Import the database.sql file.
	5	Add the MySQL JDBC Driver to the project libraries.
	6	Login using:

Username: admin
Password: admin123

	7	Run DashboardFrame.java.
Screenshots
	•	Dashboard
	•	Claim Processing
	•	Item Management
