package com.coder.domain;

import com.baomidou.mybatisplus.annotation.*;
import org.springframework.beans.factory.annotation.Value;

@TableName("users")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;
    @TableId(value="name")
    private String username;
    private String password;
    @TableLogic(value = "0", delval = "1")
    private Integer deleted;

    @Version
    private Integer version;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
