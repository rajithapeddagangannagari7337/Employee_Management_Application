package org.tk.dao;

import org.tk.controller.EmployeeController;
import org.tk.dto.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {

    EmployeeController controller = new EmployeeController();
    Connection con = controller.Connection();

    public void createEmployeeTable() throws SQLException {
        Statement st = con.createStatement();
        st.execute("create table IF NOT EXISTS employee(" +
                "id serial primary key," +
                "name varchar(50)," +
                "department varchar(50)," +
                "jobTitle varchar(50)," +
                "age int)");
    }

    // CREATE
    public Employee insertEmployee(Employee e) throws SQLException {

        PreparedStatement ps = con.prepareStatement(
                "insert into employee(name, department, jobTitle, age) values (?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
        );

        ps.setString(1, e.getName());
        ps.setString(2, e.getDepartment());
        ps.setString(3, e.getJobTitle());
        ps.setInt(4, e.getAge());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            e.setId(rs.getInt(1));
        }
        return e;
    }

    // READ ALL
    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from employee");

        while (rs.next()) {
            list.add(new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("jobTitle"),
                    rs.getInt("age")
            ));
        }
        return list;
    }

    // UPDATE
    public void updateEmployee(Employee e) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "update employee set name=?, department=?, jobTitle=?, age=? where id=?");

        ps.setString(1, e.getName());
        ps.setString(2, e.getDepartment());
        ps.setString(3, e.getJobTitle());
        ps.setInt(4, e.getAge());
        ps.setInt(5, e.getId());

        ps.executeUpdate();
    }

    // DELETE
    public void deleteEmployee(int id) throws SQLException {
        PreparedStatement ps =
                con.prepareStatement("delete from employee where id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
