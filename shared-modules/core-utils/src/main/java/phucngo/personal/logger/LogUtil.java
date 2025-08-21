package phucngo.personal.logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogUtil {
    private LogUtil() {
        // Prevent instantiation
    }

    private static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    // TRACE
    public static void trace(Class<?> clazz, String message, Object... args) {
        Logger logger = getLogger(clazz);
        if (logger.isTraceEnabled()) {
            logger.trace(message, args);
        }
    }

    // DEBUG
    public static void debug(Class<?> clazz, String message, Object... args) {
        Logger logger = getLogger(clazz);
        if (logger.isDebugEnabled()) {
            logger.debug(message, args);
        }
    }

    // INFO
    public static void info(Class<?> clazz, String message, Object... args) {
        Logger logger = getLogger(clazz);
        if (logger.isInfoEnabled()) {
            logger.info(message, args);
        }
    }

    // WARN
    public static void warn(Class<?> clazz, String message, Object... args) {
        Logger logger = getLogger(clazz);
        if (logger.isWarnEnabled()) {
            logger.warn(message, args);
        }
    }

    // ERROR
    public static void error(Class<?> clazz, String message, Object... args) {
        Logger logger = getLogger(clazz);
        if (logger.isErrorEnabled()) {
            logger.error(message, args);
        }
    }

    // ERROR with Exception
    public static void error(Class<?> clazz, String message, Throwable throwable) {
        Logger logger = getLogger(clazz);
        if (logger.isErrorEnabled()) {
            logger.error(message, throwable);
        }
    }
}
