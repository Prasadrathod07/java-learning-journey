-- Indexing , Explain and N+1 Query

/*
CREATE INDEX - statement is used to create indexes on table in databases and we do this
to speed up data retrieval


- primary key automatically create index when we use that but there is limitaion in that
  primary key if i given to employe id and i want to search that employe with email id or there name , city and phone number
  so in that case we cannot search. we need to use indexing to fastest search


two type of indexes are there like
- Single cilumn index --> created on only on column
- composition index --> created on two or more columns together
- unique idex -->
- primary key index --> automatically created by mysql when we set primary eky


- CREATE INDEX
- CREATE UNIQUE INDEX

CREATE INDEX index_name
On table_name (column1 , column2 ,..); --> we can create index on a bombination of columns --> separate by commas


CREATE UNIQUE INDEX index_name
ON table_name (column1 , column2, ..);

-- > DROP INDEX statement
   - this use to remove index --> DROP INDEX

ALTER TABLE table_name
DROP INDEX index_name;


EXPLAIN Keyword:
- Put EXPLAIN before a SELECT query to check if MySQL is using an index or scanning the whole table.
- Example: EXPLAIN SELECT * FROM employees WHERE email = 'priya@company.com';



==================
EXPLAIN

- EXPLAIN is a SQL keyword that shows how mysql executes a query behind the scenes
- insted of showing the table data it shows a report of how MySQL searched for the data

- we use to check if a query is fast or slow
- to verify whether MySQL is using an index or scanning the entire table row by row

Syntac :
        EXPLAIN SELECT*FROM students_index WHERE email = "radha@company.com"


*/




CREATE DATABASE IF NOT EXISTS index_practice;
USE index_practice;

DROP TABLE IF EXISTS employees;

CREATE TABLE employees (
                           emp_id INT PRIMARY KEY AUTO_INCREMENT,
                           name VARCHAR(100) NOT NULL,
                           email VARCHAR(150) NOT NULL,
                           department VARCHAR(50) NOT NULL,
                           city VARCHAR(50) NOT NULL,
                           salary INT NOT NULL
);

INSERT INTO employees (name, email, department, city, salary) VALUES
     ('Prasad', 'prasad@company.com', 'IT', 'Pune', 75000),
     ('Adarsh', 'adarsh@company.com', 'HR', 'Mumbai', 50000),
     ('Radha', 'radha@company.com', 'IT', 'Pune', 80000),
     ('Krishna', 'krishna@company.com', 'Finance', 'Nashik', 65000),
     ('Priya', 'priya@company.com', 'IT', 'Mumbai', 72000),
     ('Rohan', 'rohan@company.com', 'Sales', 'Pune', 45000),
     ('Sneha', 'sneha@company.com', 'HR', 'Nagpur', 52000),
     ('Amit', 'amit@company.com', 'Finance', 'Pune', 68000),
     ('Neha', 'neha@company.com', 'Sales', 'Mumbai', 48000),
     ('Vikram', 'vikram@company.com', 'IT', 'Nashik', 85000);


CREATE INDEX employee_index -- > create index index_name


CREATE INDEX index_city_name
    On employees(city);

Select * from employees where city = 'pune';

CREATE INDEX index_employee_search_filter
    ON employees (name , email , city , salary); -- > this is important if we want salary from here then there is no mean of this index because previous all columns this check first and later come to salary - so we can se this not using index
                                                 -- > let to right rule __^

CREATE INDEX index_salary
ON employees(salary);

select * from employees
where salary > 30000;



SELECT *FROM employees
WHERE department = "IT";

-- > we can drop the indexes also
ALTER TABLE employees
DROP INDEX index_employee_search_filter;


-- > EXPLAIN
EXPLAIN SELECT *FROM employees
WHERE department = "IT";



-- ===========================================================
-- N+1 Query
/*
It is a common mistake that makes app shlow because code talk to the database to many times
-> first code run 1 query to get a main list like 100 users --> SELECT * FROM users;
-> then inside a liip it run 100 seperate queries asking databse one by one details for each users
-> 1 query for first and Number of queries for later so that become 1+N

with this puts heavy load on database server
makes website or api very slow when data grows

*/

-- --> for fix this there is 2 easy soluton
-- > 1. use SQL JOIN --> asking database to combine both table and give everything in 1 trip

SELECT users.name, orders.product
FROM users
LEFT JOIN orders ON users.id = orders.user_id;

-- -> use IN Clause
 -- > first get all users , then fetch all their orders together in one single query
      -- eager loading
SELECT * FROM orders WHERE user_id IN (1, 2, 3, ..., 100);
indexes; basic `EXPLAIN`;
introduction to isolation levels and N+1 queries.