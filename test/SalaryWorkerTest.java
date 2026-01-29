import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest
{
    SalaryWorker a = new SalaryWorker(52000.0, 0, "1", "John", "Doe", "Mr.", 1990);
    SalaryWorker b = new SalaryWorker(78000.0, 0, "2", "Joeseph", "Doe", "Sir.", 1980);
    SalaryWorker c = new SalaryWorker(60000.0, 0, "3", "Jane", "Doe", "Mrs.", 1992);
    SalaryWorker d = new SalaryWorker(41000.0, 0, "4", "Smith", "Johnson", "Dr.", 2000);

    @Test
    void testToString()
    {
        assertEquals("SalaryWorker {Worker {Person{ID='1', firstName='John', lastName='Doe', title='Mr.', YOB=1990} hourlyPayRate=0.0} annualSalary=52000.0}", a.toString());
        assertEquals("SalaryWorker {Worker {Person{ID='2', firstName='Joeseph', lastName='Doe', title='Sir.', YOB=1980} hourlyPayRate=0.0} annualSalary=78000.0}", b.toString());
        assertEquals("SalaryWorker {Worker {Person{ID='3', firstName='Jane', lastName='Doe', title='Mrs.', YOB=1992} hourlyPayRate=0.0} annualSalary=60000.0}", c.toString());
        assertEquals("SalaryWorker {Worker {Person{ID='4', firstName='Smith', lastName='Johnson', title='Dr.', YOB=2000} hourlyPayRate=0.0} annualSalary=41000.0}", d.toString());
    }

    @Test
    void toCSVDataString()
    {
        assertEquals("1, John,  Doe,  Mr.,  1990, 0.0, 52000.0", a.toCSVDataString());
        assertEquals("2, Joeseph,  Doe,  Sir.,  1980, 0.0, 78000.0", b.toCSVDataString());
        assertEquals("3, Jane,  Doe,  Mrs.,  1992, 0.0, 60000.0", c.toCSVDataString());
        assertEquals("4, Smith,  Johnson,  Dr.,  2000, 0.0, 41000.0", d.toCSVDataString());
    }

    @Test
    void toJSONDataString()
    {
        assertEquals("{\"ID\":\"1\",\"firstName\":\"John\",\"lastName\":\"Doe\",\"title\":\"Mr.\",\"YOB\":1990,\"hourlyPayRate\":0.0,\"annualSalary\":52000.0}", a.toJSONDataString());
        assertEquals("{\"ID\":\"2\",\"firstName\":\"Joeseph\",\"lastName\":\"Doe\",\"title\":\"Sir.\",\"YOB\":1980,\"hourlyPayRate\":0.0,\"annualSalary\":78000.0}", b.toJSONDataString());
        assertEquals("{\"ID\":\"3\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"title\":\"Mrs.\",\"YOB\":1992,\"hourlyPayRate\":0.0,\"annualSalary\":60000.0}", c.toJSONDataString());
        assertEquals("{\"ID\":\"4\",\"firstName\":\"Smith\",\"lastName\":\"Johnson\",\"title\":\"Dr.\",\"YOB\":2000,\"hourlyPayRate\":0.0,\"annualSalary\":41000.0}", d.toJSONDataString());
    }

    @Test
    void toXMLDataString()
    {
        assertEquals("<SalaryWorker><ID>1</ID><firstName>John</firstName><lastName>Doe</lastName><title>Mr.</title><YOB>1990</YOB><hourlyPayRate>0.0</hourlyPayRate><annualSalary>52000.0</annualSalary></SalaryWorker>", a.toXMLDataString());
        assertEquals("<SalaryWorker><ID>2</ID><firstName>Joeseph</firstName><lastName>Doe</lastName><title>Sir.</title><YOB>1980</YOB><hourlyPayRate>0.0</hourlyPayRate><annualSalary>78000.0</annualSalary></SalaryWorker>", b.toXMLDataString());
        assertEquals("<SalaryWorker><ID>3</ID><firstName>Jane</firstName><lastName>Doe</lastName><title>Mrs.</title><YOB>1992</YOB><hourlyPayRate>0.0</hourlyPayRate><annualSalary>60000.0</annualSalary></SalaryWorker>", c.toXMLDataString());
        assertEquals("<SalaryWorker><ID>4</ID><firstName>Smith</firstName><lastName>Johnson</lastName><title>Dr.</title><YOB>2000</YOB><hourlyPayRate>0.0</hourlyPayRate><annualSalary>41000.0</annualSalary></SalaryWorker>", d.toXMLDataString());
    }

    @Test
    void getAnnualSalary()
    {
        assertEquals(52000.0, a.getAnnualSalary());
        assertEquals(78000.0, b.getAnnualSalary());
        assertEquals(60000.0, c.getAnnualSalary());
        assertEquals(41000.0, d.getAnnualSalary());
    }

    @Test
    void setAnnualSalary()
    {
        a.setAnnualSalary(55000.0);
        assertEquals(55000.0, a.getAnnualSalary());
        b.setAnnualSalary(80000.0);
        assertEquals(80000.0, b.getAnnualSalary());
    }

    @Test
    void calculateWeeklyPay()
    {
        assertEquals(1000.0, a.calculateWeeklyPay(40));
        assertEquals(1500.0, b.calculateWeeklyPay(40));
    }

    @Test
    void displayWeeklyPay()
    {
        a.displayWeeklyPay(40); // Expected output: "One Week Pay of Annual Salary: $1000.00"
        b.displayWeeklyPay(40); // Expected output: "One Week Pay of Annual Salary: $1500.00"
    }
}