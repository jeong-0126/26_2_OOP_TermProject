
import java.util.Map;
 
public class Activities extends Data {
    private final String role, summary;
 
    public Activities(Map<String, String> content) {
        super(content);
        this.role = require(content, "role");
        this.summary = content.getOrDefault("summary", "");
    }
 
    @Override protected String subtitle() { return role; }
 
    @Override protected String summary() {
        return summary;
    }
}