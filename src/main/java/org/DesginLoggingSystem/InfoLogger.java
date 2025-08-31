package org.DesginLoggingSystem;

public class InfoLogger extends LoggerProcessor{

    public InfoLogger(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }
    @Override
    public void logMessage(int logLevel, String message) {
        if(logLevel == 1){
            System.out.println("INFO: " + message);
        } else {
            super.logMessage(logLevel, message);
        }
    }
}
