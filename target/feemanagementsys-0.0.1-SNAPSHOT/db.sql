create database feemaneg;
\c feemaneg;

CREATE TABLE FEE_STUDENT (
    rollno VARCHAR(4000) PRIMARY KEY,
    name VARCHAR(4000),
    email VARCHAR(4000),
    sex VARCHAR(4000),
    course VARCHAR(4000),
    fee NUMERIC,
    paid NUMERIC,
    due NUMERIC,
    address VARCHAR(4000),
    contact VARCHAR(4000)
);

CREATE TABLE FEE_ACCOUNTANT (
    id SERIAL PRIMARY KEY,
    name VARCHAR(4000),
    email VARCHAR(4000),
    password VARCHAR(4000),
    address VARCHAR(4000),
    contact VARCHAR(4000)
);
