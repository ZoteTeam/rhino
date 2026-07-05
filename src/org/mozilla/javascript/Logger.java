package org.mozilla.javascript;

import java.util.function.BiConsumer;

public class Logger {
    public static BiConsumer<String, String> DEBUG = null;

    public static void debug(String title, String msg) {
        if (DEBUG != null) {
            DEBUG.accept(title, msg);
        }
    }
}
