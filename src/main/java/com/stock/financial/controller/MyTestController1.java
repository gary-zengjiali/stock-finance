/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.stock.financial.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * OrderController.
 */
@Slf4j
@RestController
public class MyTestController1 {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private Integer count429 = 3;


    @GetMapping("/post2")
    public ResponseEntity<String> post2(String name) throws InterruptedException {
        log.info("post2 test.name:{}", name);
        // 如果不需要返回429状态码，则返回其他响应
        return ResponseEntity.ok("Success");
    }


    @PostMapping("/post1")
    public ResponseEntity<String> post1(@RequestBody TestDTO obj) throws InterruptedException {
        log.info("post1 test.obj:{}", obj);
        return ResponseEntity.ok("Success");
    }

    @GetMapping("/timeoutExample")
    public ResponseEntity<String> timeoutExample(boolean isTimeout) throws InterruptedException {
        log.info("timeout test");
        Thread.sleep(1000000000000000000L);
        log.info("504-{},datetime:{}", isTimeout, sdf.format(new Date()));
        // 在这里检查是否需要返回429状态码
        boolean shouldReturn504 = true; // 根据你的业务逻辑设置true或false

        if (shouldReturn504) {
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body("Gateway Timeout");
        } else {
            // 如果不需要返回429状态码，则返回其他响应
            return ResponseEntity.ok("Success");
        }
    }


    @GetMapping("/example504")
    public ResponseEntity<String> exampleEndpoint504(boolean isTimeout) {
        System.out.println("504-" + isTimeout + "-" + sdf.format(new Date()));
        // 在这里检查是否需要返回429状态码
        boolean shouldReturn504 = true; // 根据你的业务逻辑设置true或false

        if (shouldReturn504) {
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body("Gateway Timeout");
        } else {
            // 如果不需要返回429状态码，则返回其他响应
            return ResponseEntity.ok("Success");
        }
    }


    @GetMapping("/example429")
    public ResponseEntity<String> exampleEndpoint(boolean isTimeout) {

        count429--;
        System.out.println("count429-" + count429 + ",isTimeout" + isTimeout + ",date-" + sdf.format(new Date()));

        boolean shouldReturn429 = true; // 根据你的业务逻辑设置true或false
        if (shouldReturn429) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Too Many Requests");
        } else {
            // 如果不需要返回429状态码，则返回其他响应
            count429 = 3;
            return ResponseEntity.ok("Success");
        }
//        if (count429 >= 0) {
//            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Too Many Requests");
//        } else {
//            // 如果不需要返回429状态码，则返回其他响应
//            count429 = 3;
//            return ResponseEntity.ok("Success");
//        }
    }

}
