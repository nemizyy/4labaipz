package task2;

// DeleteRequestHandler.java — приклад нового обробника
public class DeleteRequestHandler extends AbstractRequestHandler {

    @Override
    public void handle(HttpRequest request) {
        if ("DELETE".equalsIgnoreCase(request.getType())) {
            System.out.println("Обробка DELETE-запиту: " + request.getUrl());
            // Логіка обробки DELETE
        } else {
            passToNext(request);
        }
    }
}

