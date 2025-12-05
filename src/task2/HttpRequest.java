package task2;

// HttpRequest.java
public class HttpRequest {
    private String type; // GET, POST, DELETE тощо
    private String url;
    private String body;

    public HttpRequest(String type, String url) {
        this(type, url, null);
    }

    public HttpRequest(String type, String url, String body) {
        this.type = type;
        this.url = url;
        this.body = body;
    }

    public String getType() {
        return type;
    }

    public String getUrl() {
        return url;
    }

    public String getBody() {
        return body;
    }
}

