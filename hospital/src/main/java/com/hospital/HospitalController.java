package com.hospital;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Repository
interface DoctorRepo extends JpaRepository<Doctor, Long> {}

@Repository  
interface AppointmentRepo extends JpaRepository<Appointment, Long> {}

@Controller
public class HospitalController {
    
    @Autowired DoctorRepo doctorRepo;
    @Autowired AppointmentRepo appointmentRepo;
    
    @GetMapping("/") public String home() { return "login"; }
    @GetMapping("/doctors") public String doctors() { return "doctors"; }
    @GetMapping("/appointments") public String appointments() { return "appointments"; }
    @GetMapping("/admin") public String admin() { return "admin"; }
    
    @GetMapping("/login") public String login() { return "login"; }
    @GetMapping("/admin_dashboard") public String adminDashboard() { return "admin_dashboard"; }
    @GetMapping("/patient_dashboard") public String patientDashboard() { return "patient_dashboard"; }
    @GetMapping("/book_appointment") public String bookAppointment() { return "book_appointment"; }
    @GetMapping("/view_doctors") public String viewDoctors() { return "view_doctors"; }
    @GetMapping("/patient_doctors") public String patientDoctors() { return "patient_doctors"; }
    @GetMapping("/admin_doctors") public String adminDoctors() { return "admin_doctors"; }
    @GetMapping("/patient_home") public String patientHome() { return "patient_dashboard"; }
    
    @GetMapping("/api/doctors") @ResponseBody
    public List<Doctor> getDoctors() { return doctorRepo.findAll(); }
    
    @PostMapping("/api/doctors") @ResponseBody
    public Doctor addDoctor(@RequestBody Doctor doctor) { return doctorRepo.save(doctor); }
    
    @DeleteMapping("/api/doctors/{id}") @ResponseBody
    public void deleteDoctor(@PathVariable Long id) { doctorRepo.deleteById(id); }
    
    @GetMapping("/api/appointments") @ResponseBody
    public List<Appointment> getAppointments() { return appointmentRepo.findAll(); }
    
    @PostMapping("/api/appointments") @ResponseBody
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return appointmentRepo.save(appointment);
    }
    
    @DeleteMapping("/api/appointments/{id}") @ResponseBody
    public void deleteAppointment(@PathVariable Long id) {
        appointmentRepo.deleteById(id);
    }
    
    @PutMapping("/api/appointments/{id}") @ResponseBody
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        appointment.setId(id);
        return appointmentRepo.save(appointment);
    }
}