package org.example.log.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.log.config.annotation.Logging;
import org.example.log.repository.ApiRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApiService {
    private final ApiRepository apiRepository;

    @Logging
    public void getServiceMapping() {
        apiRepository.getRepoMapping();
    }
}
