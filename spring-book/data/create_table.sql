-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS book_borrow_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE book_borrow_system;

-- 1. 用户表（user）
CREATE TABLE IF NOT EXISTS `user` (
                                      `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
                                      `username` varchar(50) NOT NULL COMMENT '用户名（登录名）',
                                      `password` varchar(100) NOT NULL COMMENT '密码（建议加密存储）',
                                      `real_name` varchar(50) NOT NULL COMMENT '真实姓名',
                                      `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
                                      `role` varchar(20) NOT NULL DEFAULT 'USER' COMMENT '用户角色（USER-普通用户，ADMIN-管理员）',
                                      `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                      `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `uk_username` (`username`),
                                      UNIQUE KEY `uk_phone` (`phone`) COMMENT '手机号唯一'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表（读者信息）';

-- 2. 图书分类表（book_category）
CREATE TABLE IF NOT EXISTS `book_category` (
                                               `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
                                               `name` varchar(50) NOT NULL COMMENT '分类名称',
                                               `description` varchar(200) DEFAULT NULL COMMENT '分类描述',
                                               `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                               `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                               PRIMARY KEY (`id`),
                                               UNIQUE KEY `uk_name` (`name`) COMMENT '分类名称唯一'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='图书分类表';

-- 3. 图书表（book）
CREATE TABLE IF NOT EXISTS `book` (
                                      `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
                                      `title` varchar(100) NOT NULL COMMENT '图书标题',
                                      `author` varchar(100) NOT NULL COMMENT '作者',
                                      `isbn` varchar(20) NOT NULL COMMENT 'ISBN编号',
                                      `category_id` bigint NOT NULL COMMENT '所属分类ID（关联book_category.id）',
                                      `stock` int NOT NULL DEFAULT 0 COMMENT '库存数量',
                                      `description` text COMMENT '图书简介',
                                      `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                      `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `uk_isbn` (`isbn`) COMMENT 'ISBN唯一'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='图书表';

-- 4. 借阅记录表（borrow_record）
CREATE TABLE IF NOT EXISTS `borrow_record` (
                                               `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
                                               `user_id` bigint NOT NULL COMMENT '借阅人ID（关联user.id）',
                                               `book_id` bigint NOT NULL COMMENT '图书ID（关联book.id）',
                                               `borrow_time` datetime NOT NULL COMMENT '借阅时间',
                                               `return_time` datetime DEFAULT NULL COMMENT '归还时间（null表示未归还）',
                                               `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态（0-未归还，1-已归还）',
                                               `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                               `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                               PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='借阅记录表';