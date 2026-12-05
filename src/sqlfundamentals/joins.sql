-- JOIN is used to combine rows from two or more tables based on related column between them
/*
-- Type of joins
(INNER) JOIN - return only rows that have matching values in both tables

    --> Join and inner join will return the same result
        inner is the default join type for join , when we write join then actully writes inner join


LEFT(OUTER) JOIN -  return all rows from the left table and only the matched rows from the right table

RIGHT(OUTER) JOIN - return all the rows from the right table and only the matched rows from the left table

FULL (OUTER) JOIN - return all rows when there is a match in either the left or right table

*/

CREATE DATABASE IF NOT EXISTS join_practice;
USE join_practice;

-- Table 1: Students (Parent Table)
CREATE TABLE students (
                          student_id INT PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          city VARCHAR(100)
);

-- Table 2: Orders
CREATE TABLE orders (
                        order_id INT PRIMARY KEY,
                        student_id INT,
                        item_name VARCHAR(100) NOT NULL,
                        amount INT
);


INSERT INTO students VALUES
                         (1, 'Adarsh', 'Pune'),
                         (2, 'Radha', 'Mumbai'),
                         (3, 'Krishna', 'Nashik'),
                         (4, 'Prasad', 'Nagpur');


INSERT INTO orders VALUES
                       (101, 1, 'Laptop', 55000),
                       (102, 1, 'Mouse', 800),
                       (103, 2, 'Keyboard', 1500),
                       (104, 5, 'Monitor', 12000);


-- INNER JOIN
-- select all column
SELECT * FROM students
INNER JOIN orders
ON students.student_id = orders.student_id;

-- select all column with using AS
SELECT * FROM students AS s
INNER JOIN orders AS o
ON s.student_id = o.student_id;

-- select selected column which we want
SELECT s.name , o.item_name FROM students AS s
INNER JOIN orders AS o
ON s.student_id = o.student_id;


-- LEFT JOIN
-- return all table from the left table and the matched records from the right table
SELECT * FROM students AS s
LEFT JOIN orders AS o
ON s.student_id = O.student_id;


-- RIGHT JOIN
SELECT * FROM students AS s
RIGHT JOIN orders AS o
ON s.student_id = o.student_id;


SELECT * FROM students AS s
INNER JOIN orders AS o
ON s.student_id = o.student_id;


