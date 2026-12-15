import java.util.Map;

public class Projects extends Data {
    private final String role, summary, link;

    public Projects(Map<String, String> content) {
        super(content);
        this.role = require(content, "role");
        this.summary = content.getOrDefault("summary", "");
        this.link = content.getOrDefault("link", "");
    }

    @Override protected String titleHtml() {
        if (link == "") return super.titleHtml();
        return "<a href=\"" + escape(link) + "\">" + super.titleHtml() + "</a>";
    }

    @Override protected String subtitle() { return role; }

    @Override protected String summary() {
        return summary;
    }
}