-- Create sequences
CREATE SEQUENCE user_seq
    START WITH 1
    INCREMENT BY 1
    CACHE 1;

CREATE SEQUENCE book_seq
    START WITH 1
    INCREMENT BY 1
    CACHE 1;

-- Create USERS table
CREATE TABLE users
(
    id       BIGINT DEFAULT nextval('user_seq') NOT NULL PRIMARY KEY,
    username VARCHAR(36) NOT NULL
);
drop table books;
-- Create BOOKS table
CREATE TABLE books
(
    id     BIGINT DEFAULT nextval('book_seq') NOT NULL PRIMARY KEY,
    title  VARCHAR(36) NOT NULL,
    author VARCHAR(36) NOT NULL,
    borrowed_by_user_id     BIGINT references users(id)
);
