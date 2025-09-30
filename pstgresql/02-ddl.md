# Data Definition Language (DDL)

DDL commands are used to define and modify the structure of database objects.

## CREATE
- Create a new table:
  ```sql
  CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    age INT
  );
  ```

## ALTER
- Add a column:
  ```sql
  ALTER TABLE students ADD COLUMN email VARCHAR(100);
  ```
- Modify a column:
  ```sql
  ALTER TABLE students ALTER COLUMN age TYPE SMALLINT;
  ```

## DROP
- Delete a table:
  ```sql
  DROP TABLE students;
  ```

---
Next: [Data Manipulation Language (DML)](03-dml.md)
