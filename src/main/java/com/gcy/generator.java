package com.gcy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.IGenerateMapperMethodHandler;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.INameConvert;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.po.LikeTable;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import com.baomidou.mybatisplus.generator.keywords.MySqlKeyWordsHandler;
import com.baomidou.mybatisplus.generator.model.ClassAnnotationAttributes;
import com.baomidou.mybatisplus.generator.model.MapperMethod;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.cache.impl.PerpetualCache;
import org.apache.ibatis.type.JdbcType;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;


public class generator {

    public static void generator3() {
        String parent="com.gcy";
        String author="gaochuanyao";
        String dbPassword="123456";
        String dbName="db_wzry_054";
        String entityPackageName="entity054";  //实体类的package名称
        String mapperPackageName="mapper054"; //mapper
        String mapperXMLName="mapper054.xml";
        String servicePackageName="service054";
        String serviceImplPackageName="service054.impl054";
        String controllerPackageName="controller054";

        FastAutoGenerator.create("jdbc:mysql://127.0.0.1:3306/"+dbName+"?useUnicode=true&useSSL=false&characterEncoding=utf8","root",dbPassword)
                .globalConfig(builder -> {
                    builder.outputDir((System.getProperty("user.dir")+"/src/main/java"))
                            .disableOpenDir()
                            .author(author)
                            .enableSwagger();
                })
                .packageConfig(builder -> {
                    builder.parent(parent)
                            .entity(entityPackageName) // 设置 Entity 包名（默认值）
                            .service(servicePackageName) // 设置 Service 包名（默认值）
                            .serviceImpl(serviceImplPackageName) // 置 Service Impl 包名（默认值）设
                            .mapper(mapperPackageName) // 设置 Mapper 包名（默认值）
                            .xml(mapperXMLName) // 设置 Mapper XML 包名（默认值）
                            .controller(controllerPackageName) // 设置 Controller 包名（默认值）
                            .pathInfo(Collections.singletonMap(OutputFile.xml, System.getProperty("user.dir")+"/src/main/resources/mapper"));
                })
                .strategyConfig(builder -> {
                    builder.enableSkipView()
                            .entityBuilder().enableLombok(new ClassAnnotationAttributes("@Data","lombok.Data"))
                            .mapperBuilder().mapperAnnotation(Mapper.class);
                })
                .templateEngine(new FreemarkerTemplateEngine())
                .execute();

    }

    public static void main(String[] args) {
        generator3();
    }
}
