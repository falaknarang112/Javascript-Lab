# Java Lab Experiments

A collection of 20 Java practice programs covering collections, concurrency, JDBC, lambda expressions, streams, generics, and CSV file handling. These exercises are based on the supplied course/lab material; review each program and follow your course's collaboration and attribution rules before submitting or publishing.

## Contents

| Lab | Topic | Source file |
|---:|---|---|
| 01 | Student records and collections | `Lab01_StudentRecords.java` |
| 02 | Creating threads | `Lab02_CreatingThreads.java` |
| 03 | Thread control, join, interrupt | `Lab03_ThreadControl.java` |
| 04 | Thread states, priority, daemon | `Lab04_ThreadStates.java` |
| 05 | Race condition and synchronization | `Lab05_RaceCondition.java` |
| 06 | Synchronized block and method | `Lab06_SynchronizedBlock.java` |
| 07 | Producer-consumer with wait/notify | `Lab07_ProducerConsumer.java` |
| 08 | Executor thread pool | `Lab08_ThreadPool.java` |
| 09 | Callable, Future, scheduled task | `Lab09_CallableFuture.java` |
| 10 | MySQL connection and table setup | `Lab10_DatabaseConnection.java` |
| 11 | Basic database operations | `Lab11_DatabaseOperations.java` |
| 12 | Prepared statements | `Lab12_PreparedStatement.java` |
| 13 | Student CRUD menu | `Lab13_StudentCRUD.java` |
| 14 | ResultSet mapping | `Lab14_ResultSetMapping.java` |
| 15 | Database metadata | `Lab15_DatabaseMetadata.java` |
| 16 | Transactions and rollback | `Lab16_Transactions.java` |
| 17 | Lambda expressions and functional interfaces | `Lab17_LambdaExpressions.java` |
| 18 | Stream operations | `Lab18_StreamOperations.java` |
| 19 | Stream collectors | `Lab19_StreamCollectors.java` |
| 20 | Generics and CSV file handling | `Lab20_GenericsAndFiles.java` |

## Requirements

- JDK 21 or newer.
- MySQL Server and MySQL Connector/J are needed only for Labs 10–16.
- Labs 1–9 and 17–20 use the Java standard library.

## Compile and run on macOS / Linux

From the project directory:

```bash
chmod +x build.sh
./build.sh
java -cp bin Lab01_StudentRecords
```

To run a different lab, replace the class name. The script compiles all source files into `bin/`.

## Compile and run on Windows PowerShell

```powershell
.\build.ps1
java -cp bin Lab01_StudentRecords
```

## MySQL setup (Labs 10–16)

Create the practice database:

```sql
CREATE DATABASE IF NOT EXISTS java_lab;
```

Set connection details as environment variables. Example for macOS / Linux:

```bash
export LAB_DB_HOST="localhost:3306"
export LAB_DB_NAME="java_lab"
export LAB_DB_USER="root"
export LAB_DB_PASSWORD="your-local-mysql-password"
```

Example for Windows PowerShell:

```powershell
$env:LAB_DB_HOST = "localhost:3306"
$env:LAB_DB_NAME = "java_lab"
$env:LAB_DB_USER = "root"
$env:LAB_DB_PASSWORD = "your-local-mysql-password"
```

Keep your actual password private. Do not commit it to Git. Add the MySQL Connector/J JAR to the classpath when running JDBC labs. For example:

```bash
java -cp "bin:/path/to/mysql-connector-j.jar" Lab10_DatabaseConnection
```

On Windows, use `;` instead of `:` in the classpath separator.

Run Lab 10 first to create the `Student` table. Lab 13 changes persist in the database. Lab 16 creates a temporary `Accounts` table for its transaction demonstration. Thread output order can vary between runs.

## Adaptation notes

This working copy includes practical portability and safety improvements: configurable JDBC connection settings, `notifyAll()` in the producer-consumer example, and a parameterized receiver update in the transaction example. The original lab topics and program sequence are retained.

## Attribution

This project is an adapted study copy of material received from another contributor. Add the original repository URL and contributor name here before publishing: **[insert original source repository and contributor]**. Retain any attribution required by the original repository's license and your institution's rules.
