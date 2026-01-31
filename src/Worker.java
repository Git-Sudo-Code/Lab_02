public class Worker extends Person {
    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double calculateWeeklyPay(double hoursWorked) {
        double pay = 0;
        if (hoursWorked <= 40) {
            pay = hoursWorked * hourlyPayRate;
        } else {
            double regularPay = 40 * hourlyPayRate;
            double overtimeHours = hoursWorked - 40;
            double overtimePay = overtimeHours * (hourlyPayRate * 1.5);
            pay = regularPay + overtimePay;
        }
        return pay;
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regHours = Math.min(40, hoursWorked);
        double otHours = Math.max(0, hoursWorked - 40);

        double regPay = regHours * hourlyPayRate;
        double otPay = otHours * (hourlyPayRate * 1.5);
        double totalPay = regPay + otPay;

        System.out.println("Regular Hours: " + regHours + " | Regular Pay: $" + regPay);
        System.out.println("Overtime Hours: " + otHours + " | Overtime Pay: $" + otPay);
        System.out.println("Total Combined Pay: $" + totalPay);
    }

    @Override
    public String toCSV() {
        return super.toCSV() + ", " + hourlyPayRate;
    }

    @Override
    public String toJSON() {
        String personJson = super.toJSON();
        return personJson.substring(0, personJson.length() - 1) + ", \"hourlyPayRate\":" + hourlyPayRate + "}";
    }

    @Override
    public String toXML() {
        String personXml = super.toXML();
        return personXml.replace("</Person>", "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate></Person>");
    }
}