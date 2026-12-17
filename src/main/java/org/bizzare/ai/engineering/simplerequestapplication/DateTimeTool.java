package org.bizzare.ai.engineering.simplerequestapplication;

import org.springframework.ai.tool.annotation.Tool;

import java.time.ZonedDateTime;

public class DateTimeTool {

    @Tool(description = "Tool for getting current time")
    public String getCurrentTime() {
        return ZonedDateTime.now().toString();
    }

}
