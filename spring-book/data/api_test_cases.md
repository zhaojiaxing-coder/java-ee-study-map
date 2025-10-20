# API接口测试用例

## 1. 用户模块（User）

### 1.1 用户注册
**接口地址**：`POST /api/users`  
**请求参数**：
```json
{
  "username": "testuser",
  "password": "password123",
  "realName": "测试用户",
  "phone": "13800138000"
}
```
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1
  }
}
```

### 1.2 用户登录
**接口地址**：`POST /api/users/login`  
**请求参数**：
```json
{
  "username": "testuser",
  "password": "password123"
}
```
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "realName": "测试用户",
    "phone": "13800138000"
  }
}
```

### 1.3 查询个人信息
**接口地址**：`GET /api/users/{id}`  
**请求参数**：路径参数id=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "realName": "测试用户",
    "phone": "13800138000",
    "createTime": "2023-01-01T00:00:00",
    "updateTime": "2023-01-01T00:00:00"
  }
}
```

### 1.4 修改个人信息
**接口地址**：`PUT /api/users/{id}`  
**请求参数**：路径参数id=1
```json
{
  "realName": "更新用户",
  "phone": "13900139000"
}
```
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 1.5 修改密码
**接口地址**：`PUT /api/users/{id}/password`  
**请求参数**：路径参数id=1
```json
{
  "newPassword": "newpassword456"
}
```
**预期响应**（成功时）：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```
**预期响应**（新密码与旧密码相同时）：
```json
{
  "code": 400,
  "message": "新密码与旧密码相同",
  "data": null
}
```

## 2. 图书分类模块（BookCategory）

### 2.1 查询所有分类
**接口地址**：`GET /api/categories`  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "id": 1,
      "name": "计算机科学",
      "description": "计算机相关书籍"
    },
    {
      "id": 2,
      "name": "文学",
      "description": "文学作品"
    }
  ]
}
```

### 2.2 查询单个分类
**接口地址**：`GET /api/categories/{id}`  
**请求参数**：路径参数id=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "name": "计算机科学",
    "description": "计算机相关书籍"
  }
}
```

## 3. 图书模块（Book）

### 3.1 查询所有图书（分页）
**接口地址**：`GET /api/books?page=1&size=10`  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "title": "Spring Boot实战",
        "author": "Craig Walls",
        "isbn": "9787115456789",
        "categoryId": 1,
        "stock": 10,
        "description": "Spring Boot入门与实战指南"
      }
    ],
    "total": 1,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

### 3.2 按分类查询图书（分页）
**接口地址**：`GET /api/books/category/{cid}?page=1&size=10`  
**请求参数**：路径参数cid=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "title": "Spring Boot实战",
        "author": "Craig Walls",
        "isbn": "9787115456789",
        "categoryId": 1,
        "stock": 10,
        "description": "Spring Boot入门与实战指南"
      }
    ],
    "total": 1,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

### 3.3 按关键词搜索图书
**接口地址**：`GET /api/books/search?keyword=Spring&page=1&size=10`  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "title": "Spring Boot实战",
        "author": "Craig Walls",
        "isbn": "9787115456789",
        "categoryId": 1,
        "stock": 10,
        "description": "Spring Boot入门与实战指南"
      }
    ],
    "total": 1,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

### 3.4 查询单本图书详情
**接口地址**：`GET /api/books/{id}`  
**请求参数**：路径参数id=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "title": "Spring Boot实战",
    "author": "Craig Walls",
    "isbn": "9787115456789",
    "categoryId": 1,
    "categoryName": "计算机科学",
    "stock": 10,
    "description": "Spring Boot入门与实战指南"
  }
}
```

## 4. 借阅记录模块（BorrowRecord）

### 4.1 借阅图书（创建记录）
**接口地址**：`POST /api/borrows`  
**请求参数**：
```json
{
  "userId": 1,
  "bookId": 1
}
```
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1
  }
}
```

### 4.2 归还图书（更新记录）
**接口地址**：`PUT /api/borrows/{id}/return`  
**请求参数**：路径参数id=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "归还成功",
  "data": null
}
```

### 4.3 查询我的借阅记录（分页）
**接口地址**：`GET /api/borrows/user/{uid}?page=1&size=10`  
**请求参数**：路径参数uid=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "records": [
      {
        "id": 1,
        "bookTitle": "三体",
        "borrowTime": "2023-01-01T00:00:00",
        "status": 1,
        "returnTime": "2023-01-15T00:00:00",
        "statusDescription": "已归还"
      }
    ],
    "total": 1,
    "size": 10,
    "current": 1,
    "pages": 1
  }
}
```

### 4.4 查询单个借阅记录
**接口地址**：`GET /api/borrows/{id}`  
**请求参数**：路径参数id=1  
**预期响应**：
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "userId": 1,
    "bookId": 1,
    "borrowTime": "2023-01-01T00:00:00",
    "returnTime": "2023-01-15T00:00:00",
    "status": 1
  }
}
```