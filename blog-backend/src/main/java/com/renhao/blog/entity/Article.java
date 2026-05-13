package com.renhao.blog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("blog_article")
public class Article {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String content;
    private String contentHtml;
    private String summary;
    private String coverImage;
    private Long categoryId;
    private Integer viewCount;
    private Integer likeCount;
    private Integer isTop;
    private Integer isPublished;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer deleted;

    /** 分类名称(非数据库字段) */
    @TableField(exist = false)
    private String categoryName;

    /** 标签列表(非数据库字段) */
    @TableField(exist = false)
    private java.util.List<Tag> tags;
}
