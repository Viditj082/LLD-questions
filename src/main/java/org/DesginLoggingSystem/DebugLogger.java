package org.DesginLoggingSystem;

public class DebugLogger extends LoggerProcessor{

    public DebugLogger(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }
    @Override
    public void logMessage(int logLevel, String message) {
        if(logLevel == 2){
            System.out.println("DEBUG: " + message);
        } else {
            super.logMessage(logLevel, message);
        }
    }
}
