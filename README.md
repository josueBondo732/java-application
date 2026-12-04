# Data Validation System — Java Swing

A Java Swing desktop form for capturing and validating student information.

## Features
- Name and surname
- ID / student number
- Date of birth (YYYY-MM-DD), with calculated age range check
- Gender selection
- Contact number
- Email address
- Presence, type, length, format and range validation where appropriate
- Save (validates and confirms), Clear and Exit buttons
- Clear error messages

## Requirements
- JDK 8 or later (JDK 11+ recommended)
- Apache NetBeans or another Java IDE

## Open in NetBeans
1. Create a Java Application project named `DataValidationSystem`.
2. Use package name `datavalidationsystem`.
3. Copy `DataValidationSystem.java` into the package.
4. Build and Run the project.

Alternatively, compile from a terminal:
```bash
javac -d out src/datavalidationsystem/DataValidationSystem.java
java -cp out datavalidationsystem.DataValidationSystem
```

## Validation rules used
- Name: required, 2–60 characters, letters and common name punctuation.
- Student number: required, 5–20 letters/numbers/hyphens.
- Date of birth: required ISO date (YYYY-MM-DD), not in the future; calculated age 1–120.
- Gender: one option must be selected.
- Contact: required, 9–15 digits, optional leading plus.
- Email: required, recognisable email format, maximum 100 characters.

These are implementation choices for this sample project. Confirm with your lecturer if your class has a different required ID or phone-number format.

## Important note
The Save button validates the form and displays a success message. This version does not save records to a database or file because the assignment brief does not require a database.

## Evidence to add before submission
Take your own screenshots in NetBeans / the running application:
- Invalid input and error feedback for each required field.
- Valid input for each required field.
- Completed form with all fields valid.
- Save, Clear and Exit behaviour.

## GitHub
Create a **public** repository and commit your progress in stages. Do not upload only one final commit. Include this README and the source code.
