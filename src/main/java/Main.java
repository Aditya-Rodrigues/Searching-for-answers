public class Main {
    public static void main(String[] args) {
        try {
            InvertedIndex idx = new InvertedIndex();

            long start = System.currentTimeMillis();
            idx.buildIndex("input.txt");
            long end = System.currentTimeMillis();

            idx.writeIndex("output.txt");

            System.out.println("Runtime: " + (end - start) + " ms");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}