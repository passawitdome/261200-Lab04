public class Main
{
    public static void main(String[] args)
    {
        // Before any record: the initial limits and an average of 0
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight());

        HealthRecord student1 = new HealthRecord(120);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight()); // Expected: 120.0

        HealthRecord student2 = new HealthRecord(55);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());
        System.out.println(HealthRecord.getAverageHeight()); // Expected: 87.5

        HealthRecord student3 = new HealthRecord(280);

        // Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165 (default, as 280 is invalid)

        // Display class statistics
        HealthRecord.displayClassDetails(); // Expected: tallest=165, shortest=55, average=113.33
    }
}

