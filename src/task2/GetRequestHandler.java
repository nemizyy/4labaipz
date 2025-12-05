package task2;

// GetRequestHandler.java
public class GetRequestHandler extends AbstractRequestHandler {

    @Override
    public void handle(HttpRequest request) {
        if ("GET".equalsIgnoreCase(request.getType())) {
            System.out.println("Обробка GET-запиту: " + request.getUrl());
            // Тут могла б бути логіка бізнес-обробки GET
        } else {
            // Якщо тип не підходить — передати далі
            passToNext(request);
        }
    }
}

