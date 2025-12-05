package task2;

// AbstractRequestHandler.java
public abstract class AbstractRequestHandler implements RequestHandler {
    protected RequestHandler nextHandler;

    @Override
    public void setNextHandler(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    protected void passToNext(HttpRequest request) {
        if (nextHandler != null) {
            nextHandler.handle(request);
        } else {
            System.out.println("Немає обробника для запиту: "
                    + request.getType() + " " + request.getUrl());
        }
    }
}

