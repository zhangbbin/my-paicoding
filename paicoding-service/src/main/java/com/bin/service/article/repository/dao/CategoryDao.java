package com.bin.service.article.repository.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bin.service.article.repository.entity.CategoryDO;
import com.bin.service.article.repository.mapper.CategoryMapper;
import org.springframework.stereotype.Repository;

/**
 * 类别管理
 */
@Repository
public class CategoryDao extends ServiceImpl<CategoryMapper, CategoryDO> {
}
