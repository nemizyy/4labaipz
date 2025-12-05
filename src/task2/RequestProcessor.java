package task2;

// RequestProcessor.java
public class RequestProcessor {
    private RequestHandler firstHandler;
    private RequestHandler lastHandler;

    // Додавання обробника в кінець ланцюжка під час виконання
    public void addHandler(RequestHandler handler) {
        if (firstHandler == null) {
            firstHandler = handler;
            lastHandler = handler;
        } else {
            lastHandler.setNextHandler(handler);
            lastHandler = handler;
        }
    }

    public void process(HttpRequest request) {
        if (firstHandler != null) {
            firstHandler.handle(request);
        } else {
            System.out.println("Ланцюжок обробників порожній, ніхто не може обробити запит.");
        }
    }
}

