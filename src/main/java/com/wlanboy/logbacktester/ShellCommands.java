package com.wlanboy.logbacktester;

import java.util.logging.Logger;

import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.EnableCommand;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
@EnableCommand
public class ShellCommands {

    private static final Logger logger = Logger.getLogger(ShellCommands.class.getCanonicalName());

    @Command(name = "log", description = "Log a String")
    public String log(
      @Option(defaultValue = "Hello") String logtext
    ) {
      logger.info(logtext);
      return logtext;
    }
}
