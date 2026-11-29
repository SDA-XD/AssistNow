package com.klu.complaint;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.klu.controller.ComplaintController;
import com.klu.model.Complaint;
import com.klu.service.ComplaintService;

@WebMvcTest(ComplaintController.class)
public class ComplaintControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    ComplaintService service;

    @Test
    void createComplaintTest() throws Exception {

        when(service.createComplaint(any(Complaint.class), eq("token123")))
                .thenReturn(Map.of("message", "Complaint created successfully"));

        mockMvc.perform(post("/complaints/create")
                .header("Token", "token123")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Complaint created successfully"));
    }

    @Test
    void getAllComplaintsTest() throws Exception {

        when(service.getAllComplaints("token123"))
                .thenReturn(Map.of("message", "Complaints fetched successfully"));

        mockMvc.perform(get("/complaints/all")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Complaints fetched successfully"));
    }

    @Test
    void getComplaintByIdTest() throws Exception {

        when(service.getComplaintById(1, "token123"))
                .thenReturn(Map.of("message", "Complaint fetched successfully"));

        mockMvc.perform(get("/complaints/1")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Complaint fetched successfully"));
    }

    @Test
    void updateComplaintTest() throws Exception {

        when(service.updateComplaint(eq(1), any(Complaint.class), eq("token123")))
                .thenReturn(Map.of("message", "Complaint updated successfully"));

        mockMvc.perform(put("/complaints/update/1")
                .header("Token", "token123")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Complaint updated successfully"));
    }

    @Test
    void deleteComplaintTest() throws Exception {

        when(service.deleteComplaint(1, "token123"))
                .thenReturn(Map.of("message", "Complaint deleted successfully"));

        mockMvc.perform(delete("/complaints/delete/1")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Complaint deleted successfully"));
    }
}
