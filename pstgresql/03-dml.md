# Data Manipulation Language (DML)

DML commands are used to manage data within tables.

## INSERT
- Add new records:
  ```sql
  INSERT INTO students (name, age) VALUES ('Alice', 20);
  INSERT INTO students (name, age) VALUES ('Bob', 22);
  INSERT INTO students (name, age) VALUES ('Charlie', 19);
  INSERT INTO students (name, age) VALUES ('Diana', 21);
  INSERT INTO students (name, age) VALUES ('Eve', 23);
  ```

## UPDATE
- Modify existing records:
  ```sql
  UPDATE students SET age = 21 WHERE name = 'Alice';
  ```

## DELETE
- Remove records:
  ```sql
  DELETE FROM students WHERE name = 'Alice';
  ```

---
Next: [Data Control Language (DCL)](04-dcl.md)
