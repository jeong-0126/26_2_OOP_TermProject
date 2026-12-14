import java.util.Map;

public class Projects extends Data {
    private final String role, summary, link;

    public Projects(Map<String, String> json) {
        super(json);
        role = json.get("role");
        summary = json.getOrDefault("summary", "-");
        link = json.get("link");
    }

    @Override protected String titleHtml() {
        if (link == null) return super.titleHtml();
        return "<a href=\"" + escape(link) + "\">" + super.titleHtml() + "</a>";
    }

    @Override protected String subtitle() { return role == null ? "-" : "Role: " + role; }

    @Override protected String summary() { return summary; }
}
