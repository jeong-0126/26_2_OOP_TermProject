import java.util.Map;

public class Education extends Data {
    private final String organization, major, gpa;

    public Education(Map<String, String> json) {
        super(json);
        organization = json.getOrDefault("organization", "-");
        major = json.get("major");
        gpa = json.get("gpa");
    }

    @Override protected String subtitle() { return organization; }

    @Override protected String summary() {
        if (major == null) return "-";
        return "Major: " + major + (gpa == null ? "" : ", GPA: " + gpa);
    }
}
