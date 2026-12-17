package org.bizzare.ai.engineering.simplerequestapplication;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;

import java.time.ZonedDateTime;

@Slf4j
public class DateTimeTool {

    @Tool(description = "Tool for getting current time")
    public String getCurrentTime() {
        log.debug("Calling getCurrentTimeTool()");
        return ZonedDateTime.now().toString();
    }

}
