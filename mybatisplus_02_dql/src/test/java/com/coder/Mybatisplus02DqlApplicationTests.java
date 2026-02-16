package com.coder;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.coder.dao.UserDao;
import com.coder.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Wrapper;
import java.util.List;

@SpringBootTest
class Mybatisplus02DqlApplicationTests {

    @Autowired
    private UserDao userDao;

    @Test
    void contextLoads() {
//        // 方式1
//        QueryWrapper qw = new QueryWrapper();
//        qw.eq("name", "zhangsan");
//        List list = userDao.selectList(qw);
//        System.out.println(list);

        // 方式2
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda().lt(User::getId,1);

        // 方式3
//        LambdaQueryWrapper<User> lqw = new LambdaQueryWrapper<>();
//        lqw.lt(User::getId,1);

        // 查询投影
        LambdaQueryWrapper<User> lqw = new LambdaQueryWrapper<>();
        lqw.lt(User::getId,1);
        lqw.select(User::getId);
        lqw.groupBy(User::getUsername);
        List<User> users = userDao.selectList(lqw);
    }

}
