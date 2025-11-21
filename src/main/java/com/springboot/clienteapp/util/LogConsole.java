package com.springboot.clienteapp.util;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LogConsole {

    // Lista sincronizada: evita errores en accesos concurrentes
    private static final List<String> logs = Collections.synchronizedList(new ArrayList<>());

    private static String timestamp() {
        return LocalTime.now().withNano(0).toString();
    }

    // ------------------------ DEBUG ------------------------
    public static void debug(String message) {
        String log = "[DEBUG] " + timestamp() + " – " + message;
        logs.add(log);
        System.out.println(log);
    }

    // ------------------------ INFO -------------------------
    public static void info(String message) {
        String log = "[INFO]  " + timestamp() + " – " + message;
        logs.add(log);
        System.out.println(log);
    }

    // ------------------------ ERROR ------------------------
    public static void error(String message) {
        String log = "[ERROR] " + timestamp() + " – " + message;
        logs.add(log);
        System.err.println(log);
    }

    // ------------------------ OBTENER LOGS -----------------
    public static List<String> getLogs() {
        return logs;
    }

    // ------------------------ LIMPIAR ----------------------
    public static void clear() {
        logs.clear();
    }
}
