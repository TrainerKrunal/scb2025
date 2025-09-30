# DBMS, RDBMS, and Key Database Terminologies

## What is a DBMS?
A Database Management System (DBMS) is software that allows users to create, manage, and manipulate databases. Examples: Microsoft Access, SQLite.

## What is an RDBMS?
A Relational Database Management System (RDBMS) is a type of DBMS that stores data in tables (relations) and allows relationships between tables. Examples: PostgreSQL, MySQL, Oracle, SQL Server.

## Key Terminologies

### Schema
A schema is the overall structure or blueprint of a database. It defines how data is organized, including tables, fields, relationships, and constraints.

### Table or Relation
A table (or relation) is a collection of related data organized in rows and columns. Each table represents an entity (e.g., Students, Courses).

### Rows or Record or Tuple
A row (also called a record or tuple) is a single, complete set of related data in a table. Each row represents one instance of the entity.

Example:
| id | name   | age |
|----|--------|-----|
| 1  | Alice  | 20  |
| 2  | Bob    | 22  |

### Column or Field or Attribute
A column (also called a field or attribute) defines a specific type of data stored in a table. Each column has a name and data type (e.g., name, age).

### Data Value
A data value is the actual value stored in a cell of a table, at the intersection of a row and a column (e.g., 'Alice', 20).

---
Understanding these basic terms is essential for working with any database system, especially RDBMS like PostgreSQL.
