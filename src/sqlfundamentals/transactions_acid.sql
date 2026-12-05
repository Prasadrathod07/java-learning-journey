
-- transitions and Introduction to isolation levels
-- transition should be complete
    -- bank transaction , railway ticket booking

/*
START TRANSITION

COMMIT; - SAVE IT PERMANANTLY --> yes everything is correct save it

ROLLBACK; -- REVERT EVERYTHING UNDO --> if something went wrong revert

SAVEPOINT savepoint_name; - inside transition create checkpoints  --> jevda correct aahe te save karaycha

ROLLBACK TO savepoint_name; -->



========================
Introduction to isolation levels

- when multiple users use a database at the same time then transaction isolation levels
  control how their actions(transactions) interact. this keeps the data accurate and reliable

- isolation is a core rule of database that makes sure each transaction run independently without interfering with others

Isolation levels matters because -
    - they control how multiple transaction behave at the same time
    - they decide when one user's changes become visible to everyone else
    - balance speed and accuracy - stricly rules give safer data while looser rules make the database faster

Introduction to isolation levels

- when multiple users use a database at the same time then transaction isolation levels
  control how their actions(transactions) interact. this keeps the data accurate and reliable

- isolation is a core rule of database that makes sure each transaction run independently without interfering with others

Isolation levels matters because -
    - they control how multiple transaction behave at the same time
    - they decide when one user's changes become visible to everyone else
    - balance speed and accuracy - strictly rules give safer data while looser rules make the database faster

-->> Read Uncommitted : assume train ticket booking and there is 1 ticket then that can be seen by multiple users and all users trying to book that.
                        when first user comes and marks the ticket booked without committing, other users will immediately see "not available" because someone started booking.
                        but if first user rolls back the transaction for any reason, it will again show "available" to other users.
                        because we are showing unsaved (uncommitted) status, this problem (Dirty Read) happens.

-->> Read Committed : solution to Read Uncommitted - we show other users only committed (saved) status, not uncommitted changes.
                      if User 1 starts booking (uncommitted), User 2 still sees "available".
                      however, if User 1 finishes and commits while User 2 is still in their transaction, and User 2 checks the status again, User 2 will now see "booked" (status changes mid-transaction - Non-Repeatable Read).

-->> Repeatable Read : once a user reads the ticket status (e.g., "available"), they will see that exact same status throughout their ENTIRE transaction.
                       even if User 1 books and commits the ticket in the middle, User 2 will still see "available" until User 2 finishes their own transaction.
                       (prevents Dirty Reads and Non-Repeatable Reads, though new rows/Phantom Reads can still appear).

-->> Serializable : transactions run strictly one-by-one in a serial queue, as if only one user is using the database at a time.
                    User 2 is forced to wait until User 1 completely finishes (commits or rolls back) their transaction.
                    only after User 1 is done does User 2 start and see the final, accurate status (prevents all data problems and double-booking).


N+1 Query -->
ORM - object relational mapping

*/


CREATE DATABASE IF NOT EXISTS transaction_practice;

USE transaction_practice;

SET autocomit =0; -- > because autocomit run all time - we adding 0 so that innactive now

CREATE TABLE bank_accounts (
                               id INT PRIMARY KEY,
                               name VARCHAR(100) NOT NULL,
                               balance INT NOT NULL
);

INSERT INTO bank_accounts VALUES
                              (1, 'Prasad', 10000),
                              (2, 'Adarsh', 5000);

SELECT * FROM bank_accounts;


START TRANSACTION; -- > transaction need to start first

UPDATE bank_accounts
SET balance = balance - 1000
WHERE id = 1;

-- ROLEBACK
ROLLBACK; -- > is moeny send but not received to another bank then before comit we cando rollback

SAVEPOINT sp1; -- > if there is multiple steps and we want to save some step and go proceed then we use


UPDATE bank_accounts
SET balance = balance + 1000
WHERE id = 2;

ROLLBACK TO sp1;

COMMIT; -- > final

