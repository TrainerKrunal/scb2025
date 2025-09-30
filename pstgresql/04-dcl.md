# Data Control Language (DCL)

DCL commands are used to control access to data in the database.

## GRANT
- Give privileges to users:
  ```sql
  GRANT SELECT, INSERT ON students TO user1;
  GRANT UPDATE ON students TO user2;
  GRANT DELETE ON students TO user3;
  GRANT ALL PRIVILEGES ON students TO admin_user;
  ```

## REVOKE
- Remove privileges from users:
  ```sql
  REVOKE INSERT ON students FROM user1;
  REVOKE UPDATE ON students FROM user2;
  REVOKE ALL PRIVILEGES ON students FROM admin_user;
  ```

---
Next: [Data Query Language (DQL) - SELECT](05-dql-select.md)
