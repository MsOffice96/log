package org.example.log.repository;

import lombok.extern.slf4j.Slf4j;
import org.example.log.config.annotation.Logging;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class ApiRepository {

    @Logging
    public void getRepoMapping() {
    }
}
