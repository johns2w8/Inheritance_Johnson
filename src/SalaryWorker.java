public class SalaryWorker extends  Worker
{
    private double annualSalary;

    //overrides for toString and data string methods

    @Override
    public String toString()
    {
        return "SalaryWorker {" +
                super.toString() +
                " annualSalary=" + annualSalary +
                "}";
    }

    @Override
    public String toCSVDataString()
    {
        return super.toCSVDataString() + ", " + annualSalary;
    }

    @Override
    public String toJSONDataString()
    {
        return "{" +
                super.toJSONDataString().substring(1, super.toJSONDataString().length() - 1) +
                ",\"annualSalary\":" + annualSalary +
                "}";
    }

    @Override
    public String toXMLDataString()
    {
        return "<SalaryWorker>" +
                super.toXMLDataString().substring(8, super.toXMLDataString().length() - 9) +
                "<annualSalary>" + annualSalary + "</annualSalary>" +
                "</SalaryWorker>";
    }

    //constructors

    public SalaryWorker(double annualSalary, double hourlyPayRate, String ID, String firstName, String lastName, String title, int YOB)
    {
        super(hourlyPayRate, ID, firstName, lastName, title, YOB);
        this.annualSalary = annualSalary;
    }

    public SalaryWorker(Worker worker, double annualSalary)
    {
        super(worker.getHourlyPayRate(), worker.getID(), worker.getFirstName(), worker.getLastName(), worker.getTitle(), worker.getYOB());
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary()
    {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary)
    {
        this.annualSalary = annualSalary;
    }

    // calculate weekly pay and displayment

    @Override
    public double calculateWeeklyPay(double hoursWorked)
    {
        return annualSalary / 52;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked)
    {
        double weekPay = calculateWeeklyPay(hoursWorked);
        System.out.println("One Week Pay of Annual Salary:" + weekPay);
    }
}
