# Data Query Language (DQL) - SELECT

The SELECT statement is used to query data from tables.

## Basic SELECT
```sql
SELECT * FROM students;
SELECT name, age FROM students;
SELECT * FROM students WHERE age >= 21;
```

## WHERE Clause
```sql
SELECT * FROM students WHERE age > 18;
SELECT * FROM students WHERE name = 'Bob';
SELECT * FROM students WHERE age IN (19, 20, 21);
```

## Operators
- `=`, `!=`, `>`, `<`, `>=`, `<=`, `BETWEEN`, `IN`, `NOT IN`

## LIKE
```sql
SELECT * FROM students WHERE name LIKE 'A%';
SELECT * FROM students WHERE name LIKE '%e';
```

## NULL
```sql
SELECT * FROM students WHERE email IS NULL;
SELECT * FROM students WHERE email IS NOT NULL;
```

## Sorting
```sql
SELECT * FROM students ORDER BY age DESC;
SELECT * FROM students ORDER BY name ASC;
```

---
Next: [Aggregate Functions, Grouping, Having](06-aggregate-grouping-having.md)
