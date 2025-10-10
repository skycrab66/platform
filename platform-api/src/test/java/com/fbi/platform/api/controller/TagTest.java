package com.fbi.platform.api.controller;

import com.fbi.platform.api.BootTestBase;
import com.fbi.platform.biz.flow.TagFlow;
import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.UpdateCycle;
import com.fbi.platform.module.request.TagCreateRequest;
import com.fbi.platform.module.request.TagQueryRequest;
import lombok.val;
import org.junit.Test;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import javax.annotation.Resource;
import java.util.Arrays;

/**
 * Created by yihaibo on 2025/9/08.
 */
public class TagTest extends BootTestBase {
    private TagCreateRequest.TagCreateRequestBuilder builder;

    @Override
    public void setUp() {
        super.setUp();
        builder = TagCreateRequest.builder()
                .domain(Domain.Driver)
                .tagCode("last_7_days_order_nume2r")
                .tagName("近7天订单量2")
                .owner("yihaibo")
                .isMiningTag(0)
                .manualInstruction("")
                .wiki("")
                .state(State.Enable)
                .firstCategoryId(1)
                .secondCategoryId(2)
                .updateCycle(UpdateCycle.T1)
                .updateExplain("")
                .dataType(DataType.NumberType)
                .operator(2);
    }

    @Resource
    private TagFlow tagFlow;

    @Test
    public void testTagCreate() {
        TagCreateRequest req = builder.build();
        tagFlow.create(req);
    }

    @Test
    public void testTagUpdate() {
        TagCreateRequest req = builder
                .tagId(2L)
                .updateExplain("test")
                .build();
        tagFlow.update(req);
    }

    @Test
    public void testTagUpdateWithEnums() {
        TagCreateRequest req = builder
                .tagId(2L)
                .dataType(DataType.Enumeration)
                .enumEntries(Arrays.asList(
                        TagCreateRequest.EnumEntry.builder().code("1").name("有效").build(),
                        TagCreateRequest.EnumEntry.builder().code("2").name("无效").build()
                ))
                .build();
        tagFlow.update(req);
    }

    @Test
    public void testGetTag() {
        val r =  tagFlow.getTag(1L);
        System.out.println(r);
    }

    @Test
    public void testFindAll() {
        val query = TagQueryRequest.builder()
                .domain(Domain.Driver)
                .firstCategoryId(1)
                .state(State.Enable)
                .userName("yihaibo")
                .build();

        System.out.println(query);

        Pageable pageable = new PageRequest(0, 10);

        val r = tagFlow.getAllTags(query, pageable);

        System.out.println(r);
    }

}
