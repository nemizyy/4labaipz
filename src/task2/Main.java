package task2;

public class Main {
    public static void main(String[] args) {
        // Створюємо процесор і динамічно формуємо ланцюжок
        RequestProcessor processor = new RequestProcessor();

        // Початкові обробники: GET та POST
        processor.addHandler(new GetRequestHandler());
        processor.addHandler(new PostRequestHandler());

        // Кілька запитів різних типів
        HttpRequest getRequest = new HttpRequest("GET", "/api/users");
        HttpRequest postRequest = new HttpRequest("POST", "/api/users", "{ \"name\": \"John\" }");
        HttpRequest unknownRequest = new HttpRequest("PUT", "/api/users/1");
        HttpRequest deleteRequest = new HttpRequest("DELETE", "/api/users/1");

        System.out.println("=== Обробка GET ===");
        processor.process(getRequest);

        System.out.println("\n=== Обробка POST ===");
        processor.process(postRequest);

        System.out.println("\n=== Обробка PUT (немає обробника) ===");
        processor.process(unknownRequest); // піде через ланцюг і закінчиться помилкою

        System.out.println("\n=== Динамічне додавання обробника DELETE ===");
        processor.addHandler(new DeleteRequestHandler());

        System.out.println("\n=== Обробка DELETE після додавання нового обробника ===");
        processor.process(deleteRequest);

        System.out.println("\n=== Повторна спроба PUT (як і раніше немає обробника) ===");
        processor.process(unknownRequest);
    }
}

