create database if not exists java109_blog_system;
       use java109_blog_system;
          drop table if exists blog;
          drop table if exists user;
create table blog(
    blogId int primary key auto_increment,
    title varchar(1024),
    content varchar(4096),
    PostTime datetime,
    userId int
);
create table user(
    userId int primary key auto_increment,
    username varchar(50) unique,
    password varchar(50)
);