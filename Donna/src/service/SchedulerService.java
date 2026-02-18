package service;

import model.Project;

import java.util.ArrayList;
import java.util.List;

public class SchedulerService {

    private static final int WEEK_DAYS = 5;

    public double scheduleNextWeek(List<Project> projects) {

        System.out.println("\n===== OPTIMAL WEEK SCHEDULE =====\n");

        List<Project> valid = projects.stream()
                .filter(p ->
                        p.getRemainingDays() > 0 &&
                                p.getRemainingDays() <= p.getDeadlineDays()
                )
                .toList();

        int n = valid.size();
        
        double[][] dp = new double[n + 1][WEEK_DAYS + 1];

        for (int i = 1; i <= n; i++) {

            Project p = valid.get(i - 1);

            for (int d = 0; d <= WEEK_DAYS; d++) {

                dp[i][d] = dp[i - 1][d];

                if (p.getRemainingDays() <= d) {

                    dp[i][d] = Math.max(
                            dp[i][d],
                            dp[i - 1][d - p.getRemainingDays()] + p.getRevenue()
                    );
                }
            }
        }

        double maxRevenue = dp[n][WEEK_DAYS];

        List<Project> selected = new ArrayList<>();

        int d = WEEK_DAYS;

        for (int i = n; i > 0; i--) {

            if (dp[i][d] != dp[i - 1][d]) {

                Project p = valid.get(i - 1);
                selected.add(p);
                d -= p.getRemainingDays();
            }
        }

        int dayCounter = 0;

        for (Project p : selected) {

            for (int i = 0; i < p.getRemainingDays(); i++) {
                System.out.println("Day " + (++dayCounter) + " → " + p.getTitle());
            }

            p.setRemainingDays(0);
            p.setStatus("COMPLETED");
        }

        for (Project p : projects) {
            p.setDeadlineDays(p.getDeadlineDays() - WEEK_DAYS);
        }

        System.out.println("\n===== WEEK SUMMARY =====");
        System.out.println("Max Revenue Earned: ₹" + maxRevenue);

        return maxRevenue;
    }
}
