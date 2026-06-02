package org.example.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class UserMapperTest {
    @Test//表示一个测试方法
    public void testSave() throws Exception {
        //save方法就是做User对象变成t_user的一行数据
        User user = new User();
        //id不需要设置,因为数据库t_user表id是自增:id bigint(20) NOT NULL AUTO_INCREMENT,
        user.setName("test");
        user.setSalary(new BigDecimal(6000));
        user.setHiredate(new Date());
        System.out.println("保存前:"+user);

        //MyBatis API操作
        //解析配置文件mybatis-config.xml,同时解析UserMapper.xml映射文件
        //1.获取mybatis-config.xml配置文件的输入流
        //ctrl+alt+v :获取方法的返回类型,定义变量
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        //2.获取会话对象工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //3.获取SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //4.保存:第一个参数写映射文件里面的命名空间名称
        sqlSession.insert("org.example.mybatis.UserMapper.save", user);
        //5.提交事务,关闭资源
        sqlSession.commit();
        sqlSession.close();
        System.out.println("保存后:"+user);
    }

    @Test
    public void testUpdate() throws Exception {
        SqlSession sqlSession = MyBatisUtils.getSqlSession();

        User user = new User();
        user.setId(1L);
        user.setName("张无忌");
        user.setSalary(new BigDecimal(8000));
        user.setHiredate(new Date());

        sqlSession.insert("org.example.mybatis.UserMapper.update", user);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testDelete() throws Exception {
        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        sqlSession.insert("org.example.mybatis.UserMapper.delete", 3L);
        sqlSession.commit();
        sqlSession.close();
    }

    //查询可以不提交事务
    @Test
    public void testGet() throws Exception {
        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        User user = sqlSession.selectOne("org.example.mybatis.UserMapper.get", 1L);
        System.out.println(user);
        sqlSession.close();
    }

    @Test
    public void testGetAll() throws Exception {
        SqlSession sqlSession = MyBatisUtils.getSqlSession();
        List<User> users = sqlSession.selectList("org.example.mybatis.UserMapper.getAll");
        //iter
        for (User user : users) {
            System.out.println(user);
        }
        sqlSession.close();
    }
}
