create database travel;
use travel;

create table users(
id int primary key auto_increment,
name varchar(50)
);

create table packages(
id int primary key auto_increment,
destination varchar(50),
price int
);

create table booking(
id int primary key auto_increment,
name varchar(50),
destination varchar(50)
);
