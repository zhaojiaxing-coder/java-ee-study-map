package model;


import java.util.List;

/* DAO (Data Access Object) 属于持久层
* 持久层专门负责与数据源(数据库) 进行交互 包括数据的持久化操作(插入 更新 删除 查询)*/
public class BlogDAO {
//    通过BlogDAO 来操作 blog表

    public void insert(Blog blog){
        //    新增操作(新增博客 在提交博客之后就会用到)
    }
    public List<Blog> showBlogs(){
//       博客列表页  将所有的博客都展示出来
        return null;
    }
    public Blog getBlog(int blogId){
//        根据博客id 搜索到相对应的博客
        return null;
    }
    public void deleteBlog (int blogId){

    }
}
