package ru.netology;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class LogsController {
    private static final Logger log = LoggerFactory.getLogger(LogsController.class);

    @PutMapping("")
    public void putLog(@RequestBody String line) {
        log.info(line);
    }
}
