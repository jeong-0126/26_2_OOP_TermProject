import java.util.Map;

public abstract class Data {
    protected final String title;
    protected final int start_year;
    protected final Integer end_year; // null이면 진행 중


    protected Data(Map<String, String> content) {
        this.title = require(content, "title");                             // title을 json 파일의 "title"항목의 값으로 사용
        this.start_year = Integer.parseInt(require(content, "start_year")); // start_year을 json 파일의 "end_year"항목의 값으로 사용
        if (start_year < 2006) {
            throw new IllegalArgumentException("시작이 2006년 이전인 기록은 남길 수 없습니다.");
        }
        String end = content.get("end_year");                            // end_year을 json 파일의 "end_year"항목의 값으로 사용
        this.end_year = end == null ? null : Integer.valueOf(end);       // end_year이 공백(진행 중)인 경우 null로 대체
        if (end_year != null && end_year < start_year) {
             throw new IllegalArgumentException("종료가 시작보다 빠른 기록은 남길 수 없습니다.");
        }
    }

    protected static String require(Map<String, String> text, String key) {
        String value = text.get(key);
        if (value == null) {
            throw new IllegalArgumentException(key + "에 해당하는 항목이 누락되었습니다.");
        }
        return value;
    }

    protected static String escape(String str) {
        return str.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private String period() {
        if (end_year == null) {
            return start_year + " -";
        }
        if (end_year == start_year) {
            return String.valueOf(start_year);
        }
        else {
            return start_year + "-" + end_year;
        }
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