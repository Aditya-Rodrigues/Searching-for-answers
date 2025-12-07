import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class InvertedIndex {

    private Set<String> stop = Set.of(
            "a","and","the","to","for","you","your","they","in","of","is","are","it","on","at","that","this"
    );

    private Map<String, List<Integer>> index = new TreeMap<>();

    public void buildIndex(String filename) throws Exception {
        String text = Files.readString(Path.of(filename)).toLowerCase();
        text = text.replaceAll("[.,!?;:]", " ");
        String[] words = text.split("\\s+");

        for (int i = 0; i < words.length; i++) {
            String w = words[i].trim();
            if (w.isEmpty() || stop.contains(w)) continue;
            index.computeIfAbsent(w, k -> new ArrayList<>()).add(i);
        }
    }

    public void writeIndex(String output) throws Exception {
        try (PrintWriter out = new PrintWriter(output)) {
            out.println("{");
            int c = 0, size = index.size();
            for (var e : index.entrySet()) {
                out.print("  \"" + e.getKey() + "\": " + e.getValue());
                if (c < size - 1) out.print(",");
                out.println();
                c++;
            }
            out.println("}");
        }
    }
}