-- DML : INSERT, SELECT, UPDATE, DELETE

-- ORDER OF QUERY EXECUTION --> FROM - JOIN - WHERE - GROUP BY - HAVING - SELECT - DISTINCT - ORDER BY

-- INSERT
/*
INSERT INTO database_name.table_name (column1, column2, column3)
VALUES (value1, value2, value3);

 */

CREATE DATABASE user_management;
USE user_management;

CREATE TABLE users(
                      user_id INTEGER PRIMARY KEY AUTO_INCREMENT NOT NULL,
                      name VARCHAR(255) NOT NULL,
                      email VARCHAR(255) NOT NULL UNIQUE,
                      password VARCHAR(255) NOT NULL
);

INSERT INTO user_management.users(user_id , name , email , password)
VALUES (null , 'Adarsh' , 'adarsh@gmail.com', '1234'),
       (null , 'Rathod' , 'Rathod@gmail.com', '4321');

-- without database name it also valid if we already use --> USE Database_name
INSERT INTO users (user_id , name , email , password)
VALUES (null , 'Prasad' , 'prasad@email.com' , 'p1234'),
       (null , 'rahtod' , 'rathod@gmail.com' , 'r1234');
SELECT*FROM users;


--  withoud columns also we can write but for that make sure all columns data need to be filled with column position
INSERT INTO users
VALUES(null , 'radha' , 'radha@email.com' , 'radha1234'),
      (null , 'krishna' , 'krishna@gmail.com ', 'k1234');




-- SELECT
-- select all
SELECT*FROM users;

-- filter columns email and password
SELECT email , password FROM users;

SELECT user_id , name FROM users;

-- we can call with changing column with as like
SELECT email AS "user_email" , password FROM users;

-- distinct --> UNIQUE - no duplicates
SELECT DISTINCT (email) as 'all uniqe emails' FROM users;


-- unique combination kadu shakto
SELECT DISTINCT email , password FROM users;

-- we can filter rows also with using where like
SELECT * FROM users WHERE name = 'radha';

-- using condition also we can rows
SELECT * FROM users WHERE user_id > 103;
-- AND
SELECT * FROM users WHERE user_id > 103 AND user_id <105;
-- BETWEEN
SELECT * FROM users WHERE user_id BETWEEN 102 AND 105;



-- UPDATE
UPDATE users
SET email = '1prasad.rathod@gmail.com'
where email = 'prasad@gmail.com';

UPDATE users
SET name = 'prasad'
WHERE name = 'PRASAD R'


-- DELETE -->
DELETE FROM users
WHERE user_id > 105;




-- Type of function in SQL
SELECT MAX(users.user_id) FROM users;
SELECT MIN(users.user_id) FROM users;

SELECT AVG(user_id) FROM users;

-- COUNT() --> how many items in the rows with filter we can find
--


-- SCALAR FUNCTION
-- ABSULUTE  --> positive madhe gheun yeto
-- CEIL --> Increse by one
-- FLOOR --> decrease by one
