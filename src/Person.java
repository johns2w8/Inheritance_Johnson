import java.util.Calendar;
import java.util.Objects;

public class Person
{
    Calendar cal = Calendar.getInstance();
    int year = cal.get(Calendar.YEAR);
    private String ID;
    private String firstName;
    private String lastName;
    private String title;
    private int YOB;

    //constructor

    public Person(String ID, String firstName, String lastName, String title, int YOB)
    {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.YOB = YOB;
    }

    //get + set

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYOB() {
        return YOB;
    }

    public void setYOB(int YOB) {
        this.YOB = YOB;
    }

    //to string

    @Override
    //annotation that overwrites the default to string
    public String toString() {
        return "Person{" +
                "ID='" + ID + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", title='" + title + '\'' +
                ", YOB=" + YOB +
                '}';
    }
   //utility for debugging

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(YOB, person.YOB) &&
                Objects.equals(ID, person.ID) &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(title, person.title);
    }

   //CSV

    public String toCSVDataString()
    {
        return ID + ", " + firstName + ",  " + lastName + ",  " + title + ",  " + YOB;
    }

    public String toJSONDataString()
    {
        return "{" +
                "\"ID\":\"" + ID +"\"," + "\"firstName\":\"" + firstName +"\"," +
                "\"lastName\":\"" + lastName +"\"," +
                "\"title\":\"" + title +"\"," +
                "\"YOB\":" + YOB +
                "}";
    }

    public String toXMLDataString()
    {
        return "<Person>" +
                "<ID>" + ID + "</ID>" +
                "<firstName>" + firstName + "</firstName>" +
                "<lastName>" + lastName + "</lastName>" +
                "<title>" + title + "</title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    //name generator
    public String getFullName()
    {
        return firstName + " " + lastName;
    }

    public String getFormalName()
    {
        return title + " " + firstName + " " + lastName;
    }

    //age getter
    public String getAge()
    {
        return Integer.toString(year - YOB);
    }
    public String getAge(int year)
    {
        return Integer.toString(year - YOB);
    }

}
