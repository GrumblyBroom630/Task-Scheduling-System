package dao;

import model.Project;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {

    public void addProject(Project p) throws Exception {

        String sql = """
                INSERT INTO projects
                (title, total_duration_days, remaining_days,
                 deadline_days, revenue, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getTitle());
            ps.setInt(2, p.getTotalDurationDays());
            ps.setInt(3, p.getRemainingDays());
            ps.setInt(4, p.getDeadlineDays());
            ps.setInt(5, p.getRevenue());
            ps.setString(6, p.getStatus());

            ps.executeUpdate();
        }
    }

    public List<Project> getActiveProjects() throws Exception {

        List<Project> list = new ArrayList<>();

        String sql = "SELECT * FROM projects WHERE status != 'COMPLETED'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Project(
                        rs.getInt("project_id"),
                        rs.getString("title"),
                        rs.getInt("total_duration_days"),
                        rs.getInt("remaining_days"),
                        rs.getInt("deadline_days"),
                        rs.getInt("revenue"),
                        rs.getString("status")
                ));
            }
        }

        return list;
    }

    public void updateProject(Project p) throws Exception {

        String sql = """
                UPDATE projects
                SET remaining_days = ?, deadline_days = ?, status = ?
                WHERE project_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getRemainingDays());
            ps.setInt(2, p.getDeadlineDays());
            ps.setString(3, p.getStatus());
            ps.setInt(4, p.getId());

            ps.executeUpdate();
        }
    }
}
