public class SalaryWorker extends Worker {
    private double annualSalary;

    public SalaryWorker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate, double annualSalary) {
        super(firstName, lastName, ID, title, YOB, hourlyPayRate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weeklyPay = annualSalary / 52;
        System.out.printf("Weekly Pay: $%.2f (This is 1/52nd of the annual salary of $%.2f)\n", weeklyPay, annualSalary);
    }

    @Override
    public String toCSV() {
        return super.toCSV() + ", " + annualSalary;
    }

    @Override
    public String toJSON() {
        String workerJson = super.toJSON(); // Gets the JSON from Worker
        return workerJson.substring(0, workerJson.length() - 1) + ", \"annualSalary\":" + annualSalary + "}";
    }

    @Override
    public String toXML() {
        String workerXml = super.toXML(); // Gets the XML from Worker
        return workerXml.replace("</Person>", "<annualSalary>" + annualSalary + "</annualSalary></Person>");
    }
}