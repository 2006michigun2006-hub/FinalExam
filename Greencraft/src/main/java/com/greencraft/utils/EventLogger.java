package com.greencraft.utils;

public class EventLogger {
    static {
        Observer.getInstance().subscribe(msg -> System.out.println("[LOG] " + msg));
    }

    public static void log(String message) {
        Observer.getInstance().publish(message);
    }
}
