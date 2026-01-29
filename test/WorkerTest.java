import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WorkerTest
{
    Worker a = new Worker(30.0, "1", "John", "Doe", "Mr.", 1990);
    Worker b = new Worker(40.0, "2", "Joeseph", "Doe", "Sir.", 1980);
    Worker c = new Worker(20.0, "3", "Jane", "Doe", "Mrs.", 1992);
    Worker d = new Worker(15.75, "4", "Smith", "Johnson", "Dr.", 2000);

    @Test
    void testToString()
    {
        assertEquals("Worker {Person{ID='1', firstName='John', lastName='Doe', title='Mr.', YOB=1990} hourlyPayRate=30.0}", a.toString());
        assertEquals("Worker {Person{ID='2', firstName='Joeseph', lastName='Doe', title='Sir.', YOB=1980} hourlyPayRate=40.0}", b.toString());
        assertEquals("Worker {Person{ID='3', firstName='Jane', lastName='Doe', title='Mrs.', YOB=1992} hourlyPayRate=20.0}", c.toString());
        assertEquals("Worker {Person{ID='4', firstName='Smith', lastName='Johnson', title='Dr.', YOB=2000} hourlyPayRate=15.75}", d.toString());
    }

    @Test
    void toCSVDataString()
    {
        assertEquals("1, John,  Doe,  Mr.,  1990, 30.0", a.toCSVDataString());
        assertEquals("2, Joeseph,  Doe,  Sir.,  1980, 40.0", b.toCSVDataString());
        assertEquals("3, Jane,  Doe,  Mrs.,  1992, 20.0", c.toCSVDataString());
        assertEquals("4, Smith,  Johnson,  Dr.,  2000, 15.75", d.toCSVDataString());
    }

    @Test
    void toJSONDataString()
    {
        assertEquals("{\"ID\":\"1\",\"firstName\":\"John\",\"lastName\":\"Doe\",\"title\":\"Mr.\",\"YOB\":1990,\"hourlyPayRate\":30.0}", a.toJSONDataString());
        assertEquals("{\"ID\":\"2\",\"firstName\":\"Joeseph\",\"lastName\":\"Doe\",\"title\":\"Sir.\",\"YOB\":1980,\"hourlyPayRate\":40.0}", b.toJSONDataString());
        assertEquals("{\"ID\":\"3\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"title\":\"Mrs.\",\"YOB\":1992,\"hourlyPayRate\":20.0}", c.toJSONDataString());
        assertEquals("{\"ID\":\"4\",\"firstName\":\"Smith\",\"lastName\":\"Johnson\",\"title\":\"Dr.\",\"YOB\":2000,\"hourlyPayRate\":15.75}", d.toJSONDataString());
    }

    @Test
    void toXMLDataString()
    {
        assertEquals("<Worker><ID>1</ID><firstName>John</firstName><lastName>Doe</lastName><title>Mr.</title><YOB>1990</YOB><hourlyPayRate>30.0</hourlyPayRate></Worker>", a.toXMLDataString());
        assertEquals("<Worker><ID>2</ID><firstName>Joeseph</firstName><lastName>Doe</lastName><title>Sir.</title><YOB>1980</YOB><hourlyPayRate>40.0</hourlyPayRate></Worker>", b.toXMLDataString());
        assertEquals("<Worker><ID>3</ID><firstName>Jane</firstName><lastName>Doe</lastName><title>Mrs.</title><YOB>1992</YOB><hourlyPayRate>20.0</hourlyPayRate></Worker>", c.toXMLDataString());
        assertEquals("<Worker><ID>4</ID><firstName>Smith</firstName><lastName>Johnson</lastName><title>Dr.</title><YOB>2000</YOB><hourlyPayRate>15.75</hourlyPayRate></Worker>", d.toXMLDataString());
    }

    @Test
    void getHourlyPayRate()
    {
        assertEquals(30.0, a.getHourlyPayRate());
        assertEquals(40.0, b.getHourlyPayRate());
        assertEquals(20.0, c.getHourlyPayRate());
        assertEquals(15.75, d.getHourlyPayRate());
    }

    @Test
    void setHourlyPayRate()
    {
        a.setHourlyPayRate(35.0);
        assertEquals(35.0, a.getHourlyPayRate());
        b.setHourlyPayRate(45.0);
        assertEquals(45.0, b.getHourlyPayRate());
    }

    @Test
    void calculateWeeklyPay()
    {
        assertEquals(1650.0, a.calculateWeeklyPay(50));
        assertEquals(1200.0, a.calculateWeeklyPay(40));
        assertEquals(1600.0, b.calculateWeeklyPay(40));
        assertEquals(2200.0, b.calculateWeeklyPay(50));

    }

    @Test
    void displayWeeklyPay()
    {
        a.displayWeeklyPay(50); // Expected output: Hours Worked:50 (Overtime Hours: 10.0) Normal Weekly Pay: $1200.0 Overtime Pay: $450.0 Total Pay: $1650.0
        a.displayWeeklyPay(40); // Expected output: Hours Worked:40 Weekly Pay: $1200.0
        b.displayWeeklyPay(40); // Expected output: Hours Worked:40 Weekly Pay: $1600.0
        b.displayWeeklyPay(50); // Expected output: Hours Worked:50 (Overtime Hours: 10.0) Normal Weekly Pay: $1600.0 Overtime Pay: $600.0 Total Pay: $2200.0
    }

}