// 680610782 Passawit Saengon
public class HealthRecord
{
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    private int height; // 0 until the constructor stores the first value

    public HealthRecord(int height) {
        setHeight(height);
        counter++; // counted after setHeight, so n excludes this record there
    }

    public int getHeight() {
        return height;
    }

    // Validates height against permitted bounds and updates class-level statistics
    public void setHeight(int height) {
        int validHeight = DEFAULT_HEIGHT;
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            validHeight = height;
        }

        if (this.height == 0) {
            // New record: y' = (y*n + x) / (n + 1)
            // For the first record n is 0, so the average is simply x
            averageHeight = (averageHeight * counter + validHeight) / (counter + 1);
        } else {
            // Existing record: swap the old value for the new one, n is unchanged
            averageHeight += (double) (validHeight - this.height) / counter;
        }
        this.height = validHeight;

        if (validHeight > tallestHeight) {
            tallestHeight = validHeight;
        }
        if (validHeight < shortestHeight) {
            shortestHeight = validHeight;
        }
    }

    // Returns the tallest height recorded across the class
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Returns the shortest height recorded across the class
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Returns the average height of all records (0.0 if there are none)
    public static double getAverageHeight() {
        return averageHeight;
    }

    // Returns formatted details for this instance
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns formatted class-level height summary
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + String.format("%.2f", getAverageHeight());
    }

    // Prints the class-level height summary
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}
