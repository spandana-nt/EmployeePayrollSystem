# Employee Payroll & Attendance System

## Project Overview
The Employee Payroll & Attendance System is a Java console-based application developed as part of the CodeNova Java Internship.

It manages employee records, calculates salaries, applies tax deductions and attendance penalties, and supports searching and filtering employee information.

## Technologies Used
- Java 17
- Object-Oriented Programming
- Java Collections and File Handling
- CSV for data persistence
- BigDecimal for accurate salary calculations
- Visual Studio Code

## Features
- Add Full-Time Employees
- Add Hourly Employees
- Calculate Gross Salary
- Calculate 10% Tax Deduction
- Calculate Attendance Penalty
- Calculate Net Salary
- Search Employees by ID
- Filter Employees by Department
- Filter Employees by Designation
- Filter Employees by Employment Status
- Prevent Duplicate Employee IDs
- Save Employee Records in CSV format

## Project Structure

```text
EmployeePayrollSystem/
│
├── src/
│   ├── model/
│   │   ├── Employee.java
│   │   ├── FullTimeEmployee.java
│   │   └── HourlyEmployee.java
│   │
│   ├── service/
│   │   └── SalaryService.java
│   │
│   ├── repository/
│   │   └── EmployeeRepository.java
│   │
│   └── ui/
│       └── Main.java
│
├── data/
│   └── employees.csv
│
├── out/
└── README.md
```

## Salary Calculation
- Gross Salary: Monthly salary for full-time employees.
- Hourly Salary: Hourly rate multiplied by hours worked.
- Tax: 10% of gross salary.
- Attendance Penalty: Gross salary multiplied by absent days and divided by 30.
- Net Salary: Gross salary minus tax and attendance penalty.

## How to Compile and Run

Open the terminal in the project directory.

Compile:

```powershell
javac -d out src\model\*.java src\service\*.java src\repository\*.java src\ui\*.java
```

Run:

```powershell
java -cp out ui.Main
```

## Sample Data
Employee records are stored in `data/employees.csv`.

The application currently includes five sample employee records.

## Testing
The following tests were performed successfully:

- Employment Status Filter
- Designation Filter
- Department Filter
- Duplicate Employee ID Validation
- CSV Data Persistence

## Author
CodeNova Java Internship Participant

## Project
Employee Payroll & Attendance System
---

## Project Screenshots

### 1. Main Menu
![Main Menu](screenshots/01_Main_Menu.png)

### 2. Add Full-Time Employee
![Add Full-Time Employee](screenshots/02_Add_Full_Time_Employee.png)

### 3. Add Hourly Employee
![Add Hourly Employee](screenshots/03_Add_Hourly_Employee.png)

### 4. Search Employee
![Search Employee](screenshots/04_Search_Employee.png)

### 5. Filter by Department
![Filter by Department](screenshots/05_Filter_By_Department.png)

### 6. Filter by Employment Status
![Filter by Status](screenshots/06_Filter_By_Status.png)

### 7. Filter by Designation
![Filter by Designation](screenshots/07_Filter_By_Designation.png)