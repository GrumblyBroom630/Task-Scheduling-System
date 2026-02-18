import dao.ProjectDAO;
import model.Project;
import service.SchedulerService;

import java.util.List;
import java.util.Scanner;

public class Main {

    static int toWorkingDays(int value, String unit) {
        return switch (unit.toLowerCase()) {
            case "days" -> value;
            case "weeks" -> value * 5;
            case "months" -> value * 22;
            case "years" -> value * 260;
            default -> throw new IllegalArgumentException("Invalid unit");
        };
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        ProjectDAO dao = new ProjectDAO();
        SchedulerService scheduler = new SchedulerService();

        while (true) {

            System.out.println("""
                    1. Add Project
                    2. Generate Optimal Weekly Schedule
                    3. Exit
                    """);

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Duration value: ");
                int dVal = sc.nextInt();
                System.out.print("Duration unit (days/weeks/months/years): ");
                String dUnit = sc.next();

                System.out.print("Deadline value: ");
                int lVal = sc.nextInt();
                System.out.print("Deadline unit: ");
                String lUnit = sc.next();

                System.out.print("Revenue: ");
                int revenue = sc.nextInt();

                int durationDays = toWorkingDays(dVal, dUnit);
                int deadlineDays = toWorkingDays(lVal, lUnit);

                Project p = new Project(
                        0,
                        title,
                        durationDays,
                        durationDays,
                        deadlineDays,
                        revenue,
                        "PENDING"
                );

                dao.addProject(p);
                System.out.println("✔ Project added successfully.");
            }

            else if (choice == 2) {

                List<Project> projects = dao.getActiveProjects();

                if (projects.isEmpty()) {
                    System.out.println("No active projects.");
                    continue;
                }

                scheduler.scheduleNextWeek(projects);

                // Update all projects in DB
                for (Project p : projects) {
                    dao.updateProject(p);
                }

                System.out.println("\n✔ Database Updated.");
            }

            else {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }
}
