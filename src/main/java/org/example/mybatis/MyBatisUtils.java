package org.example.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;

/**
 * 对外提供获取SqlSession,保证SqlSessionFactory是单例
 */
public class MyBatisUtils {
    private  static SqlSessionFactory  sqlSessionFactory = null;

    static {//保证只执行一次
        try {
            InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
            //错误写法
            //SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
            //必须获取后返回给static SqlSessionFactory  sqlSessionFactory 对象
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //静态方法
    public static SqlSession getSqlSession(){
        return sqlSessionFactory.openSession();
    }
}
