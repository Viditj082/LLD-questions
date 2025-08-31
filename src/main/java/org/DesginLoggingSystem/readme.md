Benefits of Chain of Responsibility Pattern in Logging (compared to a single if-else method):
Extensibility:
Add new log levels (handlers) without modifying existing logger classes.
Separation of Concerns:
Each logger class handles only its specific log level, keeping logic clean and focused.
Flexible Configuration:
Easily change the order or combination of loggers at runtime.
Maintainability:
Isolate changes to a single logger class, reducing risk of bugs in unrelated log levels.
Open/Closed Principle:
System is open for extension (add new loggers) but closed for modification (existing code remains unchanged).

// Each logger handles its own level and passes others down the chain
LoggerProcessor loggerChain = new InfoLogger(new DebugLogger(new ErrorLogger(null)));
loggerChain.logMessage(2, "This is a debug message.");

In contrast, a single if-else method:
Mixes all log level logic together (poor separation of concerns).
Requires modifying the method for every new log level (less maintainable).
Harder to test and extend.
No runtime flexibility in logger order or combination.