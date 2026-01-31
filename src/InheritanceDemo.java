import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        // 1. Create the ArrayList of Workers
        ArrayList<Worker> payroll = new ArrayList<>();

        // 2. Create 3 Workers (First, Last, ID, Title, YOB, HourlyRate)
        payroll.add(new Worker("Bob", "Builder", "000001", "Mr.", 1980, 25.0));
        payroll.add(new Worker("Wendy", "Welder", "000002", "Ms.", 1985, 30.0));
        payroll.add(new Worker("Larry", "Laborer", "000003", "Mr.", 1990, 20.0));

        // 3. Create 3 SalaryWorkers (First, Last, ID, Title, YOB, HourlyRate(0), AnnualSalary)
        payroll.add(new SalaryWorker("Alice", "Accountant", "000004", "Mrs.", 1975, 0, 75000));
        payroll.add(new SalaryWorker("Charlie", "CEO", "000005", "Dr.", 1965, 0, 150000));
        payroll.add(new SalaryWorker("Diane", "Director", "000006", "Prof.", 1978, 0, 95000));

        // 4. Define the weekly hours for the simulation
        double[] weeklyHours = {40.0, 50.0, 40.0};

        // 5. Run the 3-week simulation loop
        for (int week = 0; week < weeklyHours.length; week++) {
            System.out.println("\n==================================================");
            System.out.println("PAY PERIOD: WEEK " + (week + 1) + " (" + weeklyHours[week] + " Hours)");
            System.out.println("==================================================");
            System.out.printf("%-20s %-15s %-10s\n", "Name", "Type", "Weekly Pay");
            System.out.println("--------------------------------------------------");

            for (Worker w : payroll) {
                // Display the name and type of worker
                System.out.printf("%-20s %-15s ", w.fullName(), w.getClass().getSimpleName());

                // Polymorphic call: calculates correctly based on class type
                w.displayWeeklyPay(weeklyHours[week]);
            }
        }
    }
}