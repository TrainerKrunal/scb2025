
# Joins in PostgreSQL

Joins are used to combine rows from two or more tables.

## Step 1: Create Tables
```sql
CREATE TABLE students (
	id INT PRIMARY KEY,
	name VARCHAR(50)
);

CREATE TABLE enrollments (
	student_id INT,
	course VARCHAR(50),
	FOREIGN KEY (student_id) REFERENCES students(id)
);
```

## Step 2: Insert Sample Data
```sql
INSERT INTO students (id, name) VALUES
	(1, 'Alice'),
	(2, 'Bob'),
	(3, 'Charlie'),
	(4, 'Diana'),
	(5, 'Eve');

INSERT INTO enrollments (student_id, course) VALUES
	(1, 'Math'),
	(2, 'Science'),
	(3, 'Math'),
	(4, 'History');
```

## Step 3: Perform Joins

## INNER JOIN
```sql
SELECT students.name, enrollments.course
FROM students
INNER JOIN enrollments ON students.id = enrollments.student_id;
-- Returns only students who have enrollments
```

## LEFT OUTER JOIN
```sql
SELECT students.name, enrollments.course
FROM students
LEFT OUTER JOIN enrollments ON students.id = enrollments.student_id;
-- Returns all students, with NULL for those not enrolled
```

## RIGHT OUTER JOIN
```sql
SELECT students.name, enrollments.course
FROM students
RIGHT OUTER JOIN enrollments ON students.id = enrollments.student_id;
-- Returns all enrollments, with NULL for students not found
```

## FULL OUTER JOIN
```sql
SELECT students.name, enrollments.course
FROM students
FULL OUTER JOIN enrollments ON students.id = enrollments.student_id;
-- Returns all students and all enrollments, matching where possible
```

---
End of basics.
