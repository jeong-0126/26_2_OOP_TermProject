import java.util.Map;

/** 모든 블록의 공통 부모. 블록 HTML의 뼈대를 담당한다. */
public abstract class Data {
    protected final String title;
    protected final int startYear;
    protected final Integer endYear; // null이면 진행 중

    protected Data(Map<String, String> json) {
        title = require(json, "title");
        startYear = Integer.parseInt(require(json, "start_year"));
        String end = json.get("end_year");
        endYear = end == null ? null : Integer.valueOf(end);
        if (startYear < 2006 || (endYear != null && endYear < 2006)) {
            throw new IllegalArgumentException("2006년 이전의 기록은 남길 수 없습니다.");
        }
    }

    private static String require(Map<String, String> json, String key) {
        String value = json.get(key);
        if (value == null) throw new IllegalArgumentException("필수 항목이 없습니다: " + key);
        return value;
    }

    protected static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private String period() {
        if (endYear == null) return startYear + " -";
        return endYear == startYear ? "" + startYear : startYear + "-" + endYear;
    }

    /** 하위 클래스가 정하는 부분 */
    protected abstract String subtitle();
    protected abstract String summary();

    protected String titleHtml() {
        return escape(title);
    }

    public String toHtml() {
        return "                <div class=\"mini-block\">\n"
             + "                    <h3>" + titleHtml() + "</h3>\n"
             + "                    <span class=\"year\">" + period() + "</span>\n"
             + "                    <p>" + escape(subtitle()) + "</p>\n"
             + "                    <p class=\"summary\">" + escape(summary()) + "</p>\n"
             + "                </div>\n";
    }
}
