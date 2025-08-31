package org.DesginLoggingSystem;

// This problem demonstrates the Chain of Responsibility design pattern by creating a logging system with different log levels (INFO, DEBUG, ERROR).
public class Main {
    public static void main(String[] args) {

        LoggerProcessor logger  = new InfoLogger(new DebugLogger(new ErrorLogger(null)));
        logger.logMessage(2," This is a debug message ");
        logger.logMessage(1," This is an info message ");
        logger.logMessage(3," This is an error message ");
    }
}
