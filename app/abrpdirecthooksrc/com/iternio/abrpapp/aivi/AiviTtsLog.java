package com.iternio.abrpapp.aivi;

import android.content.Context;

/** Production no-op trace shim: the v2 ABRP backend emits no runtime logs. */
public final class AiviTtsLog {
    private AiviTtsLog() {}
    static void setContext(Context value) {}
    static void i(String message) {}
    static void w(String message) {}
    static void w(String message, Throwable error) {}
    static void e(String message, Throwable error) {}
    static void flush() {}

    // Optional debug DEX; only fixed state codes, never navigation text.
    public static void state(String code) {
        try {
            Class<?> logger = Class.forName("com.iternio.abrpapp.byddebug.StartupLogProvider");
            logger.getMethod("recordHookState", String.class).invoke(null, code);
        } catch (ReflectiveOperationException | LinkageError ignored) {}
    }

}
