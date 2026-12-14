import java.util.Map;

public class Activities extends Data {
    private final String role, summary;

    public Activities(Map<String, String> json) {
        super(json);
        role = json.getOrDefault("role", "-");
        summary = json.getOrDefault("summary", "-");
    }

    @Override protected String subtitle() { return role; }

    @Override protected String summary() { return summary; }
}
