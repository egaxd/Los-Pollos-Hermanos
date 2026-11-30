package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Reads and writes UTF-8 CSV records, including escaped and multiline fields. */
final class Csv {
    private Csv() {}

    static List<List<String>> read(Path path) throws IOException {
        String content = Files.readString(path, StandardCharsets.UTF_8);
        List<List<String>> rows = new ArrayList<>();
        List<String> row = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        boolean closedQuote = false;

        for (int i = 0; i < content.length(); i++) {
            char current = content.charAt(i);
            if (quoted) {
                if (current == '"') {
                    if (i + 1 < content.length() && content.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    } else {
                        quoted = false;
                        closedQuote = true;
                    }
                } else {
                    field.append(current);
                }
                continue;
            }

            if (closedQuote) {
                if (current == ',') {
                    row.add(field.toString());
                    field.setLength(0);
                    closedQuote = false;
                } else if (current == '\n' || current == '\r') {
                    row.add(field.toString());
                    addRow(rows, row);
                    row = new ArrayList<>();
                    field.setLength(0);
                    closedQuote = false;
                    if (current == '\r' && i + 1 < content.length() && content.charAt(i + 1) == '\n') i++;
                } else if (!Character.isWhitespace(current)) {
                    throw new IOException("Carácter inesperado después de un campo entrecomillado en " + path);
                } else {
                    field.append(current);
                }
                continue;
            }

            if (current == '"') {
                if (field.length() == 0) quoted = true;
                else field.append(current);
            } else if (current == ',') {
                row.add(field.toString());
                field.setLength(0);
            } else if (current == '\n' || current == '\r') {
                row.add(field.toString());
                addRow(rows, row);
                row = new ArrayList<>();
                field.setLength(0);
                if (current == '\r' && i + 1 < content.length() && content.charAt(i + 1) == '\n') i++;
            } else {
                field.append(current);
            }
        }

        if (quoted) throw new IOException("Campo CSV sin comilla de cierre en " + path);
        if (!row.isEmpty() || field.length() > 0 || closedQuote) {
            row.add(field.toString());
            addRow(rows, row);
        }
        return rows;
    }

    private static void addRow(List<List<String>> rows, List<String> row) {
        if (row.size() != 1 || !row.get(0).isEmpty()) rows.add(row);
    }

    static void write(Path path, List<List<String>> rows) throws IOException {
        List<String> records = new ArrayList<>(rows.size());
        for (List<String> row : rows) {
            List<String> escapedFields = new ArrayList<>(row.size());
            for (String field : row) escapedFields.add(escape(field == null ? "" : field));
            records.add(String.join(",", escapedFields));
        }
        Files.write(path, records, StandardCharsets.UTF_8);
    }

    private static String escape(String field) {
        if (field.indexOf(',') < 0 && field.indexOf('"') < 0
                && field.indexOf('\n') < 0 && field.indexOf('\r') < 0) return field;
        return '"' + field.replace("\"", "\"\"") + '"';
    }
}
