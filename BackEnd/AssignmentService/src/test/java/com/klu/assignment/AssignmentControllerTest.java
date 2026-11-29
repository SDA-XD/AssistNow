
package com.klu.assignment;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.klu.controller.AssignmentController;
import com.klu.model.Assignment;
import com.klu.service.AssignmentService;

@WebMvcTest(AssignmentController.class)
class AssignmentControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    AssignmentService service;

    @Test
    void testCreateAssignment() throws Exception {

        when(service.createAssignment(any(Assignment.class), eq("token123")))
                .thenReturn(Map.of("message", "Assignment created successfully"));

        mockMvc.perform(post("/assignments/create")
                .header("Token", "token123")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Assignment created successfully"));
    }

    @Test
    void testGetAllAssignments() throws Exception {

        when(service.getAllAssignments("token123"))
                .thenReturn(Map.of("message", "Assignments fetched successfully"));

        mockMvc.perform(get("/assignments/all")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Assignments fetched successfully"));
    }

    @Test
    void testGetAssignmentById() throws Exception {

        when(service.getAssignmentById(1, "token123"))
                .thenReturn(Map.of("message", "Assignment found"));

        mockMvc.perform(get("/assignments/1")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Assignment found"));
    }

    @Test
    void testUpdateAssignment() throws Exception {

        when(service.updateAssignment(eq(1), any(Assignment.class), eq("token123")))
                .thenReturn(Map.of("message", "Assignment updated successfully"));

        mockMvc.perform(put("/assignments/update/1")
                .header("Token", "token123")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Assignment updated successfully"));
    }

    @Test
    void testDeleteAssignment() throws Exception {

        when(service.deleteAssignment(1, "token123"))
                .thenReturn(Map.of("message", "Assignment deleted successfully"));

        mockMvc.perform(delete("/assignments/delete/1")
                .header("Token", "token123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Assignment deleted successfully"));
    }
}
