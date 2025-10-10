package com.fbi.platform.biz.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Configuration
@Data
public class TagSourceConfig {
    @Value("${source.bigdata.url}")
    private String bigDataUrl;
    @Value("${source.bigdata.token}")
    private String bigDataToken;
}
