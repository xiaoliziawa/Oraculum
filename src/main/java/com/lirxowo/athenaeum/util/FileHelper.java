package com.lirxowo.athenaeum.util;

import java.io.Closeable;
import java.io.IOException;

public final class FileHelper {

    public static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException ignored) {
            }
        }
    }

    private FileHelper() {
    }
}
