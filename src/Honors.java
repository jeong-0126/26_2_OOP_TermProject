import java.util.Map;

public class Honors extends Data {
    private final String organization, awarded, cost;

    public Honors(Map<String, String> json) {
        super(json);
        organization = json.getOrDefault("organization", "-");
        awarded = json.getOrDefault("awarded", "-");
        cost = json.get("cost");
    }

    @Override protected String subtitle() { return organization; }

    @Override protected String summary() {
        return cost == null ? awarded : awarded + ", $" + cost;
    }
}
