package org.DesginLoggingSystem;

public abstract class LoggerProcessor {

    private static final int INFO = 1;
    private static final int DEBUG = 2;
    private static final int ERROR = 3;

    private LoggerProcessor nextLogger;

    public LoggerProcessor(LoggerProcessor loggerProcessor)
    {
        this.nextLogger = loggerProcessor;
    }

    public void logMessage(int logLevel, String message){

        if(this.nextLogger != null){
            this.nextLogger.logMessage(logLevel, message);
        }

    }

}
