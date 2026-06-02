package org.example.mybatis;

import java.util.List;

public interface UserMapper {
    //Mapper映射器里面的方法对应的在映射文件UserMapper.xml进行配置
    //save的user对象id是为null,update必须有值
    void save(User user);
    void update(User user);
    void delete(Long id);
    User get(Long id);
    List<User> getAll();
}
