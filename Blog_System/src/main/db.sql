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
insert into blog(1,'这是第一篇博客','# 从今天开始我要认真写博客',now(),1);
insert into blog(1,'这是第二篇博客','# 从昨天开始我要认真写博客',now(),1);
insert into blog(1,'这是第三篇博客','# 从前天开始我要认真写博客',now(),1);
insert into user(1,'zhangan','123');
insert into user(2,'zhangsan','123');
