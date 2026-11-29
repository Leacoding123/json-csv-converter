**JSON CSV Converter Tutorial**

The goal of this tutorial is to explain how to build and run the JSON CSV Converter by converting a CSV file into JSON file.

**Prerequisites**

Make sure the following software is installed:
- Java 21
- Apache Maven

Verify the installation:
- java --version
- mvn --version

**Build the Project**

Clone the repository and build the project:

```bash
git clone https://github.com/Leacoding123/json-csv-converter.git
cd json-csv-converter
mvn clean package
```

**Run the Application**

Start the application:

```bash 
mvn exec:java
```

Follow the prompts displayed in the terminal.

**Example: CSV to JSON**

**Create a CSV file**

Create a file named sample.csv: 
```
name, age
Alice, 20
Bob, 25
```

Run the converter and choose the CSV to JSON option.

Enter the path 
```
sample.csv
```

Expected JSON output:

```
[
  {
    "name": "Alice",
    "age": "20"
  },
  {
    "name": "Bob",
    "age": "25"
  }
]
```

**Run the Tests**

Execute the unit tests:

```
mvn test
```

**Run Static Analysis**

Execute Checkstyle:

```
mvn checkstyle:check
```
