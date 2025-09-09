package com.bin.web.front.test;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "test")
@Tag(name = "测试Controller")
public class TestController {

    /**
     * 测试 Knife4j
     *
     * @return
     */
    @RequestMapping(value = "/testKnife4j", method = RequestMethod.POST)
    @Operation(summary = "测试Knife4j")
    public String testKnife4j() {
        return "菲菲宝，knife5j一切正常！";
    }
}
