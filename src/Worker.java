import java.util.Objects;

public class Worker extends Person
{
    private double hourlyPayRate;

//overrides for toString and data string methods

    @Override
    public String toString()
    {

        return "Worker {" +
                super.toString() +
                " hourlyPayRate=" + hourlyPayRate +
                "}";
    }

    @Override
    public String toCSVDataString()
    {
        return super.toCSVDataString() + ", " + hourlyPayRate;
    }

    @Override
    public String toJSONDataString()
    {
        return "{" +
                super.toJSONDataString().substring(1, super.toJSONDataString().length() - 1) +
                ",\"hourlyPayRate\":" + hourlyPayRate +
                "}";
    }

    @Override
    public String toXMLDataString()
    {
        return "<Worker>" +
                super.toXMLDataString().substring(8, super.toXMLDataString().length() - 9) +
                "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>" +
                "</Worker>";
    }

    // Override for equals method
    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Worker worker = (Worker) o;
        return Objects.equals(hourlyPayRate, worker.hourlyPayRate);
    }

    //constructors

    public Worker(double hourlyPayRate, String ID, String firstName, String lastName, String title, int YOB)
    {
        super(ID, firstName, lastName, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public Worker(Person person, double hourlyPayRate)
    {
        super(person.getID(), person.getFirstName(), person.getLastName(), person.getTitle(), person.getYOB());
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate()
    {
        return hourlyPayRate;
    }

    public void setHourlyPayRate(double hourlyPayRate)
    {
        this.hourlyPayRate = hourlyPayRate;
    }

    //calculation and display methods

    public double calculateWeeklyPay(double hoursWorked)
    {
        if (hoursWorked > 40)
        {
            double overtimeHours = hoursWorked - 40;
            double overtimePay = overtimeHours * (hourlyPayRate * 1.5);
            double regularPay = 40 * hourlyPayRate;
            return regularPay + overtimePay;
        }
        else
        {
            return hoursWorked * hourlyPayRate;
        }

    }
    public void displayWeeklyPay(double hoursWorked)
    {
        if (hoursWorked > 40)
        {
            double overtimeHours = hoursWorked - 40;
            double overtimePay = overtimeHours * (hourlyPayRate * 1.5);
            double regularPay = 40 * hourlyPayRate;
            double combinedPay = regularPay + overtimePay;
            System.out.println("Hours Worked:" + hoursWorked + " (Overtime Hours: " + overtimeHours + ")" + " Normal Weekly Pay: $" + regularPay + " Overtime Pay: $" + overtimePay + " Total Pay: $" + combinedPay);
        }
        else
        {
            double weeklyPay = calculateWeeklyPay(hoursWorked);
            System.out.println("Hours Worked:" + hoursWorked + " Weekly Pay: $" + weeklyPay);
        }
    }
}

