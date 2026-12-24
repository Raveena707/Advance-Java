# Login and Registration (Servlets + JDBC)

- Passwords are stored as salted PBKDF2 hashes
- Prepared statements prevent SQL injection
- Output is escaped to prevent script injection
- One database connection per request

## Setup
1. Widen the password column: `ALTER TABLE uinfo MODIFY pass VARCHAR(255);`
2. Set the `DB_PASSWORD` environment variable for your server.
3. Deploy on a `javax.servlet` server such as Tomcat 9.

Accounts created before hashing was added must be registered again.
