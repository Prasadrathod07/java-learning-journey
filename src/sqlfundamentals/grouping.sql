-- Group By , Having Clause and relationships and ERD
/*
- group by checks all the lines and and wherever the column values are the same it puts those rows into a single group

the group by statement group rows that have the same values int summary rows
 - it used with aggregate functions like --> COUNT() , MAX() , MIN() , SUM() , AVF()

Syntax:
       SELECT column_name(s)
       FROM table_name
       GROUP BY column_name(s);
*/

CREATE DATABASE IF NOT EXISTS group_practice;
USE group_practice;

CREATE TABLE sales(
                      order_id INT PRIMARY KEY UNIQUE AUTO_INCREMENT ,
                      name VARCHAR(100) NOT NULL,
                      product VARCHAR(100) NOT NULL ,
                      price INTEGER NOT NULL,
                      city VARCHAR(100) NOT NULL
)

    INSERT INTO sales VALUES
    (NULL, 'prasad', 'electronics' , 20000 , 'pune'),
    (NULL, 'Adarsh', 'Clothing', 3500, 'Pune'),
    (NULL, 'Radha', 'Electronics', 15000, 'Mumbai'),
    (NULL, 'Krishna', 'Groceries', 2500, 'Mumbai'),
    (NULL, 'Priya', 'Electronics', 18000, 'Nashik'),
    (NULL, 'Rohan', 'Clothing', 4000, 'Pune'),
    (NULL, 'Sneha', 'Groceries', 1500, 'Nashik');

SELECT * FROM sales;


-- group by ---> check rows and make group of similar rows elements
-- practice :
SELECT city from sales group by city;


SELECT product FROM sales
GROUP BY product;


SELECT city , sum(price) FROM sales GROUP BY city;


SELECT city , SUM(price) AS city_sale
FROM sales
GROUP BY city;


SELECT city , sum(price) FROM sales GROUP BY city;



SELECT city, SUM(price) AS bill_by_city FROM sales GROUP BY city
order by bill_by_city ASC;


-- Having Clause

-- the having clause is used to apply a filter on the result of group by based on the specific condition
-- write having clause after group by

SELECT city , COUNT(price) AS sale_by_city
FROM sales
GROUP BY city

HAVING COUNT(price) > 2
ORDER BY sale_by_city DESC ;



-- ============================================================

-- ER model
/*
logical representation

Entity - Relationship model

- logical view

- ER diagram madhun aaplyala baghunch kalat ki kiti table astil kay columns astil tyat ani kay relationship astil konala foreign key dyaycha vagere

- let assume Student as Entity and Course also a Entity
  - Student kade roll number , age , address ashe attributes asu shaktat yala schema mahntat

== Rectangular/square --> entity eg. students
== circular -->  attributes eg , students chi mahiti like rolle number , age , class
== diamond --> relationship

-- tyeps of attribute
   - single(registration number) vs multivalued attributes (mobile number - 2 pn asu shaktat , multiple address - permanent - temp)
   - simple(age) vs composed (students name - first name , middle , last)
   - stored(date or birthday) vd derived attributs (derived mahnje date or birth varun age kadu shakto yala aapan dotted circle ne denoted karto)
   - key (unique value aste - registration number / primary key) --> underline ne represent
   -

*/



-- one to one relationship
/*
employee - department
--> there is employe and department table but in both there is is relationship in both
    employee relation with department and department with this employee
*/

-- ont to many relationship
/*
 user , order

 if there is a user with name prasad who can order anything from ecommerce , multiple products
 so in this case prasad is one who have user_id but there is multiple order so each order have relation
 with prasad so that is one to many relationship

 - user ek aahe pn online kahi shoping order kiti pn asu shaktat
 - many madhe ji primary key asel tich primary key asel relationship table madhe
 -
 */

-- many to many relationship
/*
 students , course

 is there is a students who joined a course so he can study any course from there so students have multiple options
 like that a course is ready and any student can join that course so there is many to many relationship present

 - primary key will be new unique , composite key
 */



-- ==========================================================
--  LIMIT & OFFSET

-- order by is used to sort the result data in ascending or descending order
-- LIMIT helps in retrieving a specific number of rows
-- limit offset , count is used for pagination
-- pagination
-- in a single page we cannot load all the data , that take time to load and not good practice as per industry
-- we divide data in pages and for that we need limit and offset

SELECT * FROM sales ORDER BY order_id LIMIT 2; -- starting che 2 de ,

SELECT * FROM sales ORDER BY order_id LIMIT 2 OFFSET 2; -- OFFSET mean first 2 skip


/*
lets assume we have thousands of rows of data so we cannot load that in website single page right
 so for that we need to do proper pagination like first page only showing 10 rows and after clicking on next there should be next 10 need to present and so on

*/


-- lets do pagination of this
CREATE TABLE sales(
                      order_id INT PRIMARY KEY UNIQUE AUTO_INCREMENT ,
                      name VARCHAR(100) NOT NULL,
                      product VARCHAR(100) NOT NULL ,
                      price INTEGER NOT NULL,
                      city VARCHAR(100) NOT NULL
)

    INSERT INTO sales VALUES
    (NULL, 'prasad', 'electronics' , 20000 , 'pune'),
    (NULL, 'Adarsh', 'Clothing', 3500, 'Pune'),
    (NULL, 'Radha', 'Electronics', 15000, 'Mumbai'),
    (NULL, 'Krishna', 'Groceries', 2500, 'Mumbai'),
    (NULL, 'Priya', 'Electronics', 18000, 'Nashik'),
    (NULL, 'Rohan', 'Clothing', 4000, 'Pune'),
    (NULL, 'Sneha', 'Groceries', 1500, 'Nashik');

SELECT * FROM sales ORDER BY order_id LIMIT 3 OFFSET 0; -- this means start from 0 and limit is 3 only
SELECT * FROM sales ORDER BY order_id LIMIT 3 OFFSET 3; -- start from 3 to next 3


-- another syntax
SELECT * FROM sales ORDER BY order_id 0, 3; --> start from 0 to next 3
SELECT * FROM sales ORDER BY order_id 3 , 3;


SELECT * FROM sales ORDER BY price DESC LIMIT 3; ---> MOST EXPENSIVE 3