import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void  main(String[] args)
    {
        Worker worker1 = new Worker(30.0, "W001", "John", "Doe", "Mr.", 1985);
        Worker worker2 = new Worker(25.0, "W002", "Jane", "Smith", "Ms.", 1990);
        Worker worker3 = new Worker(35.0, "W003", "Jim", "Brown", "Dr.", 1985);
        SalaryWorker salaryWorker1 = new SalaryWorker(60000.0, 0, "SW001", "Alice", "Johnson", "Mrs.", 1980);
        SalaryWorker salaryWorker2 = new SalaryWorker(75000.0, 0, "SW002", "Bob", "Davis", "Mr.", 1975);
        SalaryWorker salaryWorker3 = new SalaryWorker(50000.0, 0, "SW003", "Charlie", "Miller", "Ms.", 1992);

        List<Worker> workers = new ArrayList<>();
        workers.add(worker1);
        workers.add(worker2);
        workers.add(worker3);
        workers.add(salaryWorker1);
        workers.add(salaryWorker2);
        workers.add(salaryWorker3);

//        workers.forEach(System.out::println);
        double[] hoursWorked = {40, 50, 40};

        for (int week = 0; week < hoursWorked.length; week++)
        {
            System.out.println("Week " + (week + 1) + " Hours Worked: " + hoursWorked[week]);
            for (Worker worker : workers)
            {
                System.out.print(worker.getFirstName() + " " + worker.getLastName() + ": " + "$" + worker.calculateWeeklyPay(hoursWorked[week]));
                System.out.println();
            }
            System.out.println();

        }

    }

}
