package internship;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Turns the raw JSON returned by InternshipSearch into readable text
 * and can save it to a file.
 */
public final class ResultFormatter {
    private static final String INDENT = "  ";

    private ResultFormatter() {
    }

    /** Re-indents a JSON string so it is easy to read. Does not change the data. */
    public static String prettyPrint(String json) {
        if (json == null || json.isBlank()) {
            return "";
        }

        StringBuilder out = new StringBuilder();
        int level = 0;
        boolean inString = false;
        boolean escaped = false;

        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);

            if (inString) {
                out.append(c);
                if (escaped) {
                    escaped = false;
                } else if (c == '\\') {
                    escaped = true;
                } else if (c == '"') {
                    inString = false;
                }
                continue;
            }

            switch (c) {
                case '"':
                    inString = true;
                    out.append(c);
                    break;
                case '{':
                case '[':
                    out.append(c);
                    char next = nextNonSpace(json, i + 1);
                    if (next == '}' || next == ']') {
                        break; // empty object/array stays on one line
                    }
                    level++;
                    newLine(out, level);
                    break;
                case '}':
                case ']':
                    if (isEmptyContainerClose(out)) {
                        out.append(c);
                    } else {
                        level--;
                        newLine(out, level);
                        out.append(c);
                    }
                    break;
                case ',':
                    out.append(c);
                    newLine(out, level);
                    break;
                case ':':
                    out.append(": ");
                    break;
                default:
                    if (!Character.isWhitespace(c)) {
                        out.append(c);
                    }
            }
        }
        return out.toString();
    }

    /** Saves text to "<baseName>_yyyyMMdd_HHmmss.json" in the current folder. */
    public static Path saveToFile(String content, String baseName) throws IOException {
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path path = Paths.get(baseName + "_" + stamp + ".json");
        Files.writeString(path, content, StandardCharsets.UTF_8);
        return path;
    }

    private static void newLine(StringBuilder out, int level) {
        out.append('\n');
        for (int i = 0; i < level; i++) {
            out.append(INDENT);
        }
    }

    private static char nextNonSpace(String s, int from) {
        for (int i = from; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return s.charAt(i);
            }
        }
        return '\0';
    }

    // True when the last character written was an opening { or [ (i.e. the container is empty).
    private static boolean isEmptyContainerClose(StringBuilder out) {
        if (out.length() == 0) {
            return false;
        }
        char last = out.charAt(out.length() - 1);
        return last == '{' || last == '[';
    }
}
