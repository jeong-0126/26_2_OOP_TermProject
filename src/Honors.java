import java.util.Map;

public class Honors extends Data {
    private final String organization, awarded, cost;

    public Honors(Map<String, String> content) {
        super(content);
        this.organization = require(content, "organization");
        this.awarded = content.getOrDefault("awarded"."");
        this.cost = require(content, "cost");
    }

    @Override protected String subtitle() { return organization; }

    @Override protected String summary() {
        return (awarded == "" ? "" : awarded + ", ") + "$" + cost;
    }
}
