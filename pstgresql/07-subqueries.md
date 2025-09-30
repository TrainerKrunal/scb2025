# Subqueries

A subquery is a query nested inside another query.

## In SELECT
```sql
SELECT name, (SELECT AVG(age) FROM students) AS avg_age FROM students;
SELECT name, age FROM students WHERE age = (SELECT MAX(age) FROM students);
```

## In WHERE
```sql
SELECT * FROM students WHERE age > (SELECT AVG(age) FROM students);
SELECT * FROM students WHERE age IN (SELECT age FROM students WHERE age < 21);
```

## In FROM
```sql
SELECT * FROM (SELECT * FROM students WHERE age > 18) AS adult_students;
SELECT avg_age FROM (SELECT AVG(age) AS avg_age FROM students) AS stats;
```

---
Next: [Joins](08-joins.md)
