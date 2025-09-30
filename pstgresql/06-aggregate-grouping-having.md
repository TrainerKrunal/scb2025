# Aggregate Functions, Grouping, and HAVING

## Aggregate Functions
- `COUNT()`, `SUM()`, `AVG()`, `MIN()`, `MAX()`

Example:
```sql
SELECT COUNT(*) FROM students;
SELECT AVG(age) FROM students;
SELECT MIN(age) FROM students;
SELECT MAX(age) FROM students;
SELECT SUM(age) FROM students;
```

## GROUP BY
```sql
SELECT age, COUNT(*) FROM students GROUP BY age;
SELECT age, AVG(age) FROM students GROUP BY age;
SELECT name, COUNT(*) FROM students GROUP BY name;
```

## HAVING
- Used to filter groups:
```sql
SELECT age, COUNT(*) FROM students GROUP BY age HAVING COUNT(*) > 1;
SELECT name, COUNT(*) FROM students GROUP BY name HAVING COUNT(*) = 1;
```

---
Next: [Subqueries](07-subqueries.md)
