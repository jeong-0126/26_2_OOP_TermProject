import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
        String html = Files.readString(Path.of("template.html"))
            .replace("{{styles}}", Files.readString(Path.of("styles.css")))
            .replace("{{education}}", section("education", "Education", Education::new))
            .replace("{{honors}}", section("honors", "Honors &amp; Scholarships", Honors::new))
            .replace("{{projects}}", section("projects", "Projects", Projects::new))
            .replace("{{activities}}", section("activities", "Academic Activities", Activities::new));
        Files.writeString(Path.of("index.html"), html);
        System.out.println("index.html 생성 완료");
    }

    /** data/{name} 폴더의 JSON을 파일명 순서로 읽어 한 섹션을 만든다. */
    private static String section(String name, String heading,
            Function<Map<String, String>, ? extends Data> factory) throws IOException {
        List<Path> files;
        try (Stream<Path> stream = Files.list(Path.of("data", name))) {
            files = stream.filter(p -> p.toString().endsWith(".json")).sorted().collect(Collectors.toList());
        }
        StringBuilder blocks = new StringBuilder();
        for (Path file : files) {
            try {
                Data data = factory.apply(Json.parse(Files.readString(file)));
                blocks.append(data.toHtml());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(file + ": " + e.getMessage(), e);
            }
        }
        return "        <div class=\"" + name + "-block block\">\n"
             + "            <h2>" + heading + "</h2>\n"
             + "            <div class=\"mini-blocks\">\n"
             + blocks
             + "            </div>\n"
             + "        </div>\n";
    }
}
