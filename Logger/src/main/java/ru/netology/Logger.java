package ru.netology;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    protected int num = 1;
    private static Logger instance;

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String msg) {
        String timestamp = new SimpleDateFormat("dd.mm.yyyy HH:mm:ss").format(new Date());
        System.out.println("[" + timestamp + " " + num++ + "] " + msg);
    }
}
