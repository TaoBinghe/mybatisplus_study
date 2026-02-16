package com.coder;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

public class Generator {
    public static void main(String[] args) {
        // 1. 创建代码生成器对象
        AutoGenerator autoGenerator = new AutoGenerator();

        // 2. 数据源配置
        DataSourceConfig dataSource = new DataSourceConfig();
        dataSource.setDriverName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/mybatisplus_db?serverTimezone=UTC");
        dataSource.setUsername("root");
        dataSource.setPassword("root");
        autoGenerator.setDataSource(dataSource);

        // 3. 全局配置
        GlobalConfig globalConfig = new GlobalConfig();
        globalConfig.setOutputDir(System.getProperty("user.dir") + "/mybatisplus_03_generator/src/main/java");
        globalConfig.setAuthor("coder");
        globalConfig.setOpen(false); // 禁止生成后打开文件夹
        globalConfig.setFileOverride(true); // 覆盖已生成文件
        globalConfig.setMapperName("%sDao"); // 设置数据层接口名
        globalConfig.setIdType(IdType.ASSIGN_ID); // 设置主键生成策略
        autoGenerator.setGlobalConfig(globalConfig);

        // 4. 包配置
        PackageConfig packageConfig = new PackageConfig();
        packageConfig.setParent("com.coder");
        packageConfig.setEntity("domain");
        packageConfig.setMapper("dao");
        autoGenerator.setPackageInfo(packageConfig);

        // 5. 策略配置
        StrategyConfig strategyConfig = new StrategyConfig();
        strategyConfig.setInclude("tbl_user"); // 设置要生成的表名
        strategyConfig.setTablePrefix("tbl_"); // 设置过滤表前缀
        strategyConfig.setNaming(NamingStrategy.underline_to_camel); // 表名下划线转驼峰
        strategyConfig.setColumnNaming(NamingStrategy.underline_to_camel); // 列名下划线转驼峰
        strategyConfig.setEntityLombokModel(true); // 使用Lombok
        strategyConfig.setRestControllerStyle(true); // 使用@RestController风格
        strategyConfig.setLogicDeleteFieldName("deleted"); // 逻辑删除字段名
        strategyConfig.setVersionFieldName("version"); // 乐观锁字段名
        autoGenerator.setStrategy(strategyConfig);

        // 6. 执行生成
        autoGenerator.execute();
    }
}
