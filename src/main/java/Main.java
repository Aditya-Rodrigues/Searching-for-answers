public class Main {
    public static void main(String[] args) {
        try {
            InvertedIndex idx = new InvertedIndex();
            idx.buildIndex("input.txt");
            idx.writeIndex("output.txt");
            System.out.println("Inverted index created successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}