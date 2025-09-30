# Database Normalization: 1NF, 2NF, and 3NF

## What is Normalization?
Normalization is the process of organizing data in a database to reduce redundancy and improve data integrity. It involves dividing large tables into smaller, related tables and defining relationships between them.

## First Normal Form (1NF)
- A table is in 1NF if:
  - All columns contain only atomic (indivisible) values.
  - Each column contains values of a single type.
- **Example (Not in 1NF):**
  | student_id | name  | courses           |
  |------------|-------|-------------------|
  | 1          | Alice | Math, Science     |
  | 2          | Bob   | History           |
- **1NF Conversion:**
  | student_id | name  | course   |
  |------------|-------|----------|
  | 1          | Alice | Math     |
  | 1          | Alice | Science  |
  | 2          | Bob   | History  |

## Second Normal Form (2NF)
- A table is in 2NF if:
  - It is in 1NF.
  - All non-key attributes are fully functionally dependent on the entire primary key (no partial dependency).
- **Example (Not in 2NF):**
  | student_id | course   | student_email |
  |------------|----------|---------------|
  | 1          | Math     | alice@mail.com|
  | 1          | Science  | alice@mail.com|
- **2NF Conversion:**
  - Split into two tables:
    - Students: | student_id | name  | student_email   |
                |------------|-------|-----------------|
                | 1          | Alice | alice@mail.com  |
                | 2          | Bob   | bob@mail.com    |
    - Enrollments: | student_id | course   |
                   |------------|----------|
                   | 1          | Math     |
                   | 1          | Science  |
                   | 2          | History  |

## Third Normal Form (3NF)
- A table is in 3NF if:
  - It is in 2NF.
  - There are no transitive dependencies (non-key attributes do not depend on other non-key attributes).
- **Example (Not in 3NF):**
  | student_id | name  | course   | instructor_name |
  |------------|-------|----------|-----------------|
  | 1          | Alice | Math     | Dr. Smith       |
  | 2          | Bob   | History  | Dr. Jones       |
- **3NF Conversion:**
  - Split into:
    - Students: | student_id | name  |
                |------------|-------|
                | 1          | Alice |
                | 2          | Bob   |
    - Courses: | course   | instructor_name |
                |----------|-----------------|
                | Math     | Dr. Smith       |
                | History  | Dr. Jones       |
    - Enrollments: | student_id | course   |
                   |------------|----------|
                   | 1          | Math     |
                   | 2          | History  |

---
Normalization helps keep your database efficient, consistent, and free from unnecessary duplication.
