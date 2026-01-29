import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    class PersonTest
    {
        Person a = new Person("1", "John", "Doe", "Mr.", 1990);
        Person b = new Person("2", "Joeseph", "Doe", "Sir.", 1980);
        Person c = new Person("3", "Jane", "Doe", "Mrs.", 1992);
        Person d = new Person("4", "Smith", "John", "Dr.", 2000);


        @Test
        void getID()
        {
            assertEquals("1", a.getID());
            assertEquals("2", b.getID());
            assertEquals("3", c.getID());
            assertEquals("4", d.getID());
        }

        @Test
        void setID()
        {
            a.setID("10");
            assertEquals("10", a.getID());
            b.setID("20");
            assertEquals("20", b.getID());
        }

        @Test
        void getFirstName()
        {
            assertEquals("John", a.getFirstName());
            assertEquals("Joeseph", b.getFirstName());
            assertEquals("Jane", c.getFirstName());
            assertEquals("Smith", d.getFirstName());
        }

        @Test
        void setFirstName()
        {
            a.setFirstName("Johnny");
            assertEquals("Johnny", a.getFirstName());
            b.setFirstName("Joe");
            assertEquals("Joe", b.getFirstName());
        }

        @Test
        void getLastName()
        {
            assertEquals("Doe", a.getLastName());
            assertEquals("Doe", b.getLastName());
            assertEquals("Doe", c.getLastName());
            assertEquals("John", d.getLastName());
        }

        @Test
        void setLastName()
        {
            a.setLastName("Smith");
            assertEquals("Smith", a.getLastName());
            b.setLastName("Johnson");
            assertEquals("Johnson", b.getLastName());
        }

        @Test
        void getTitle()
        {
            assertEquals("Mr.", a.getTitle());
            assertEquals("Sir.", b.getTitle());
            assertEquals("Mrs.", c.getTitle());
            assertEquals("Dr.", d.getTitle());
        }

        @Test
        void setTitle()
        {
            a.setTitle("Mx.");
            assertEquals("Mx.", a.getTitle());
            b.setTitle("Prof.");
            assertEquals("Prof.", b.getTitle());
        }

        @Test
        void getYOB()
        {
            assertEquals(1990, a.getYOB());
            assertEquals(1980, b.getYOB());
            assertEquals(1992, c.getYOB());
            assertEquals(2000, d.getYOB());
        }

        @Test
        void setYOB()
        {
            a.setYOB(2000);
            assertEquals(2000, a.getYOB());
            b.setYOB(1995);
            assertEquals(1995, b.getYOB());
        }

        @Test
        void testToString()
        {
            assertEquals("Person{ID='1', firstName='John', lastName='Doe', title='Mr.', YOB=1990}", a.toString());
            assertEquals("Person{ID='2', firstName='Joeseph', lastName='Doe', title='Sir.', YOB=1980}", b.toString());
        }

        @Test
        void testEquals()
        {
            Person e = new Person("1", "John", "Doe", "Mr.", 1990);
            assertTrue(a.equals(e));
            assertFalse(a.equals(b));
        }

        @Test
        void toCSVDataString()
        {
            assertEquals("1, John,  Doe,  Mr.,  1990", a.toCSVDataString());
            assertEquals("2, Joeseph,  Doe,  Sir.,  1980", b.toCSVDataString());
        }

        @Test
        void toJSONDataString()
        {
            assertEquals("{\"ID\":\"1\",\"firstName\":\"John\",\"lastName\":\"Doe\",\"title\":\"Mr.\",\"YOB\":1990}", a.toJSONDataString());
            assertEquals("{\"ID\":\"2\",\"firstName\":\"Joeseph\",\"lastName\":\"Doe\",\"title\":\"Sir.\",\"YOB\":1980}", b.toJSONDataString());
        }

        @Test
        void toXMLDataString()
        {
            assertEquals("<Person><ID>1</ID><firstName>John</firstName><lastName>Doe</lastName><title>Mr.</title><YOB>1990</YOB></Person>", a.toXMLDataString());
            assertEquals("<Person><ID>2</ID><firstName>Joeseph</firstName><lastName>Doe</lastName><title>Sir.</title><YOB>1980</YOB></Person>", b.toXMLDataString());
        }

        @Test
        void getFullName()
        {
            assertEquals("John Doe", a.getFullName());
            assertEquals("Joeseph Doe", b.getFullName());
        }

        @Test
        void getFormalName()
        {
            assertEquals("Mr. John Doe", a.getFormalName());
            assertEquals("Sir. Joeseph Doe", b.getFormalName());
        }

        @Test
        void getAge()
        {
            assertEquals("34", a.getAge(2024));
            assertEquals("44", b.getAge(2024));
        }

        @Test
        void testGetAge()
        {
            assertEquals("36", a.getAge());
            assertEquals("46", b.getAge());
        }
    }
