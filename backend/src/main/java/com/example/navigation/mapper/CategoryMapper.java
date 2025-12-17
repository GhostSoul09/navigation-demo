package com.example.navigation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.navigation.model.Category;
import com.example.navigation.model.Site;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    @Select("SELECT * FROM category")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "icon", column = "icon"),
            @Result(property = "sites", column = "id", javaType = List.class, many = @Many(select = "findSitesByCategoryId"))
    })
    List<Category> findAllWithSites();

    @Select("SELECT * FROM site WHERE category_id = #{categoryId}")
    List<Site> findSitesByCategoryId(Long categoryId);
}
