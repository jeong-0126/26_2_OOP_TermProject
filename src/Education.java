import java.util.Map;

public class Education extends Data {
    private final String organization, major, gpa;

    public Education(Map<String, String> content) {
        super(content);
        this.organization = require(content, "organization");
        this.major = require(content, "major");
        this.gpa = content.getOrDefault("gpa","");
    }

    @Override protected String subtitle() { return organization; }

    @Override protected String summary() {
        return major + (gpa == "" ? "" : ", GPA: " + gpa);
    }
}