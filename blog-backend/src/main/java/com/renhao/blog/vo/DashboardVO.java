package com.renhao.blog.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardVO {
    private Long articleCount;
    private Long categoryCount;
    private Long tagCount;
    private Long totalViews;
}
