import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** 외부 라이브러리 없이 쓰는 간단한 파서. 중첩 없는 객체(문자열, 정수, null)만 지원한다. */
public final class Json {
    private static final Pattern PAIR = Pattern.compile(
        "\\s*\"(\\w+)\"\\s*:\\s*(?:\"((?:\\\\[\"\\\\/]|[^\"\\\\])*)\"|(\\d+)|null)\\s*(,|$)");

    public static Map<String, String> parse(String text) {
        String s = text.replace("\uFEFF", "").trim();
        if (!s.startsWith("{") || !s.endsWith("}")) {
            throw new IllegalArgumentException("JSON은 { }로 감싸야 합니다.");
        }
        s = s.substring(1, s.length() - 1).trim();
        Map<String, String> map = new HashMap<>();
        Matcher m = PAIR.matcher(s);
        int pos = 0;
        String separator = "";
        while (pos < s.length()) {
            if (!m.find(pos) || m.start() != pos) {
                throw new IllegalArgumentException("JSON 형식 오류: " + s.substring(pos));
            }
            String value = m.group(2) != null
                ? m.group(2).replaceAll("\\\\([\"\\\\/])", "$1")
                : m.group(3);
            map.put(m.group(1), value);
            separator = m.group(4);
            pos = m.end();
        }
        if (",".equals(separator)) throw new IllegalArgumentException("마지막 쉼표를 지워 주세요.");
        return map;
    }
}
