-- DDL --> CREATE TABLE , Primary and foreign key , constraints
/*
CREATE
ALTER
DROP
TRUNCATE
*/

-- create database
CREATE DATABASE Campus;

 -- create database if not exist
CREATE DATABASE IF NOT EXISTS Campus;


-- Drop database
DROP DATABASE Campus;

DROP DATABASE IF EXISTS Campus;


     -- DDL Commands for create table
     /*
     I want to create table of user with user id , name , email and passwords
      */

     CREATE TABLE user(
         user_id INTEGER,
         name VARCHAR(255),
         email VARCHAR(255),
         password VARCHAR(255)
     );

     DROP TABLE IF EXISTS user;

-- Properties of an Ideal Database
/*
- Data Integrity : data should be valid ,trrue
Constraints - database madhe chukicha data jau nko mahnun aapan constraints lavto
   - PRIMARY KEY : each id should be unique and cannot be empty
   - UNIQUE : dont allow duplicate value
   - NOT NULL - dont allow empty
   - CHECK - stops wrong digits (like price < 0)
   - FOREIGN KEY - connnect the 2 tables and discunnect the connection of table which is not present
   - Default
*/

-- Not Null  , unique , primary key
 CREATE TABLE users(
     user_id INT NOT NULL,
     name VARCHAR NOT NULL (255),
     email VARCHAR (255) NOT NULL UNIQUE ,
     password VARCHAR(255) NOT NULL,

     CONSTRAINT user_email_unique UNIQUE (email), -- name for a constraint and we can easily remove contrain if we dont want and we can add at multiple column from here
     CONSTRAINT user_ok PRIMARY KEY (user_id) --
 );

 DROP TABLE users;

-- CHECK
CREATE TABLE students(
    student_id INTEGER PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    age INTEGER

    CONSTRAINT student_age_check CHECK ( age > 6 AND age<25 )
);

-- default
CREATE TABLE ticket(
    ticket_id INTEGER PRIMARY KEY,
    name VARCHAR(255) NOT NULL ,
    travel_date DATE DEFAULT
);


-- foreign key
-- creating 2 tables customer with cid , name , email and second table order with orderid , cid , date

CREATE TABLE customer (
    cid INT PRIMARY KEY NOT NULL ,
    name VARCHAR(255) NOT NULL ,
    email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE order(
    order_id INT PRIMARY KEY NOT NULL ,
    cid INT,
    date DATE DEFAULT CURRENT_DATE NOT NULL

    CONSTRAINT order_fk FOREIGN KEY(cid) REFERENCES customer(cid)
);


-- ALTER TABLE : use to modify the structure of an existing table including add column , delete column , modify column
-- we can add new column , we can change position of the column

-- in customer table if we are adding new column then we do
 ALTER TABLE customer ADD COLUMN password VARCHAR(255) NOT NULL;

 ALTER TABLE customer ADD COLUMN date DATE DEFAULT CURRENT_DATE;

 -- If we want to change the position of the column then we use after , before
 ALTER TABLE customer Add COLUMN surname VARCHAR(255) NOT NULL AFTER name;

 -- delete the column
 ALTER TABLE customer DROP COLUMN surname;
  --multiple column with comma
 alter table customer
 drop column surename ,
 drop column date;


 -- modify
 ALTER TABLE customer MODIFY COLUMN surname INTEGER;


-- TRUNCATE : this command is used to remove all rows from the table but structure or the table still exists
   TRUNCATE TABLE customer;

-- RENAME
-- create database
CREATE DATABASE campus;
USE campus
CREATE TABLE class_a (
                         id INT PRIMARY KEY NOT NULL,
                         name VARCHAR(150) NOT NULL
);
ALTER TABLE class_a RENAME TO first_year;

SELECT * FROM class_a;
SELECT * FROM first_year;
SHOW tables;


--FOREIGN KEY
CREATE TABLE mess(
                     id  INT PRIMARY KEY NOT NULL,
                     name VARCHAR(150) NOT NULL,
                     roll_number INT UNIQUE NOT NULL,

                     CONSTRAINT student_id FOREIGN KEY (roll_number) REFERENCES first_year(roll_number)
);


--CHECK
CREATE TABLE mess (
                      id INT PRIMARY KEY NOT NULL,
                      name VARCHAR(150) NOT NULL,
                      roll_number INT UNIQUE NOT NULL,
                      age INT NOT NULL,
                      CONSTRAINT valid_age CHECK (age > 5)
);
