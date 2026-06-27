package com.wlanboy.logbacktester;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ShellCommands implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(ShellCommands.class);

    @Value("${message:Hello}")
    private String message;

    @Value("${count:1}")
    private int count;

    @Value("${level:INFO}")
    private String level;

    @Value("${interval:0}")
    private long interval;

    @Override
    public void run(String... args) throws Exception {
        for (int i = 0; i < count; i++) {
            switch (level.toUpperCase()) {
                case "WARN"  -> logger.warn(message);
                case "ERROR" -> logger.error(message);
                case "DEBUG" -> logger.debug(message);
                default      -> logger.info(message);
            }
            if (interval > 0 && i < count - 1) {
                Thread.sleep(interval);
            }
        }
    }
}
