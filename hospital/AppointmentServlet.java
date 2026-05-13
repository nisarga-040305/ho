package com.hospital.servlet;

import com.hospital.db.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patient_name");
        String doctorName = request.getParameter("doctor_name");
        String appointmentDate = request.getParameter("appointment_date");

        try {
            Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "INSERT INTO appointments(patient_name, doctor_name, appointment_date, status) VALUES(?,?,?,?)"
            );

            ps.setString(1, patientName);
            ps.setString(2, doctorName);
            ps.setString(3, appointmentDate);
            ps.setString(4, "Booked");

            ps.executeUpdate();

            response.getWriter().println("Appointment Booked Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}