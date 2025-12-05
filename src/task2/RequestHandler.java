package task2;

// RequestHandler.java
public interface RequestHandler {
    void setNextHandler(RequestHandler nextHandler);
    void handle(HttpRequest request);
}
