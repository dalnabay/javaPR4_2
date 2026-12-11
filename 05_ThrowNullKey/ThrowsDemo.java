public class ThrowsDemo {
    private String getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            return "data for " + key;
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            return "No data";
        }
    }

    public static void main(String[] args) {
        ThrowsDemo example = new ThrowsDemo();
        System.out.println(example.getDetails(null));
    }
}
