package com.example.redis;

import ch.qos.logback.core.net.SyslogOutputStream;

public class Retry {
    public void printTest() {
        System.out.println("Yes Printing");
        System.out.println("Yes Printing");
        System.out.println("Yes Printing");
        System.out.println("Yes Printing");
    }

    public String printTestt() {
        return "Yes Printing";
    }
}
