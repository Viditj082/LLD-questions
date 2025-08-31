package org.DesginLoggingSystem;

public class ErrorLogger extends LoggerProcessor{

    public ErrorLogger(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }
    @Override
    public void logMessage(int logLevel, String message) {
        if(logLevel == 3){
            System.out.println("Error: " + message);
        } else {
            super.logMessage(logLevel, message);
        }
    }
}
