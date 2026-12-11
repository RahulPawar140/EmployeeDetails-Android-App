
# Employee Details Android App

An Android application developed using Java and XML that fetches employee information from a REST API and displays it in a user-friendly interface.

## Features

- Fetches employee data from a remote JSON API.
- Displays all employees using ListView.
- Shows individual employee details.
- Displays employee name, age, and salary.
- Supports navigation between the employee list and details screen.
- Includes a back button to return to the employee list.

## Technologies Used

- Java
- XML
- Android Studio
- REST API
- JSON
- HttpURLConnection
- ListView

## API Integration

**API Endpoint:**

https://aamras.com/dummy/EmployeeDetails.json

The application sends an HTTP GET request, retrieves JSON data, parses employee information, and displays it in the application.

## Project Structure

```text
EmployeeDetails/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/employeedetails/
│           │       ├── MainActivity.java
│           │       ├── Employee.java
│           │       ├── EmployeeAdapter.java
│           │       └── EmployeeDetailActivity.java
│           ├── res/
│           │   └── layout/
│           │       ├── activity_main.xml
│           │       └── activity_employee_detail.xml
│           └── AndroidManifest.xml
├── build.gradle.kts
└── settings.gradle.kts
```

## How to Run

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Start an Android emulator or connect an Android device.
5. Click the Run button.

## Developer

**Rahul Pawar**

- GitHub: https://github.com/RahulPawar140
- LinkedIn: https://linkedin.com/in/rahulpawar120/

---

Developed as part of the Android Developer Assignment.
