package org.example.log.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.log.config.annotation.Logging;
import org.example.log.service.ApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api")
@RequiredArgsConstructor
//@Slf4j
public class ApiController {
    private static final Logger log = LoggerFactory.getLogger(ApiController.class);
    private final ApiService apiService;

    @GetMapping
    @Logging // aop log (logback-spring.xml에 패키지 단위로 설정할때 조심해야 되는 부분)
    public ResponseEntity<?> getMapping(){
        log.info("\nMethod\nApiController getMapping "); // 관심사 분리 필요
        apiService.getServiceMapping();
        return null;
    }
}
