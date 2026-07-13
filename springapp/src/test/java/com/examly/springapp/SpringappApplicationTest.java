package com.examly.springapp;

import com.examly.springapp.controller.ResumeController;
import com.examly.springapp.model.Resume;
import com.examly.springapp.service.ResumeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ResumeController.class)
public class SpringappApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ResumeService resumeService;

    private Resume sampleResume;

    @BeforeEach
    public void setup() {
        sampleResume = new Resume();
        sampleResume.setId(1L);
        sampleResume.setFullName("John Doe");
        sampleResume.setEmail("john@example.com");
        sampleResume.setPhone("1234567890");
        sampleResume.setSummary("Sample Summary");
        sampleResume.setSkills(Arrays.asList("Java", "Spring"));
        sampleResume.setEducation(Arrays.asList("B.Tech"));
        sampleResume.setExperience(Arrays.asList("Company A"));
    }

    // Test 1: Check annotations like @RestController, @Service
    @Test
    public void SpringBoot_ProjectAnalysisAndUMLDiagram_TestAnnotationsPresence() {
        org.assertj.core.api.Assertions.assertThat(
                ResumeController.class.isAnnotationPresent(org.springframework.web.bind.annotation.RestController.class)
        ).isTrue();
        org.assertj.core.api.Assertions.assertThat(
                com.examly.springapp.service.ResumeService.class.isAnnotationPresent(org.springframework.stereotype.Service.class)
        ).isTrue();
    }

    // Test 2: POST /api/resumes
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestSaveResume() throws Exception {
        Mockito.when(resumeService.saveResume(Mockito.any())).thenReturn(sampleResume);

        mockMvc.perform(post("/api/resumes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"John Doe\",\"email\":\"john@example.com\",\"phone\":\"1234567890\",\"summary\":\"Sample Summary\",\"skills\":[\"Java\"],\"education\":[\"B.Tech\"],\"experience\":[\"Company A\"]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("John Doe"));
    }

    // Test 3: GET /api/resumes (non-empty)
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestGetAllResumes() throws Exception {
        Mockito.when(resumeService.getAllResumes()).thenReturn(Arrays.asList(sampleResume));

        mockMvc.perform(get("/api/resumes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("john@example.com"));
    }

    // Test 4: GET /api/resumes/{id} (found)
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestGetResumeById() throws Exception {
        Mockito.when(resumeService.getResume(1L)).thenReturn(sampleResume);

        mockMvc.perform(get("/api/resumes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.phone").value("1234567890"));
    }

    // Test 5: DELETE /api/resumes/{id} (found)
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestDeleteResume() throws Exception {
        Mockito.when(resumeService.getResume(1L)).thenReturn(sampleResume);

        mockMvc.perform(delete("/api/resumes/1"))
                .andExpect(status().isOk());
    }

    // Test 6: GET /api/resumes/{id}/pdf (found)
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestPDFGeneration() throws Exception {
        Mockito.when(resumeService.getResume(1L)).thenReturn(sampleResume);

        mockMvc.perform(get("/api/resumes/1/pdf"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_PDF));
    }

    // Test 7: Validate PDF headers
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestPDFHeaders() throws Exception {
        Mockito.when(resumeService.getResume(1L)).thenReturn(sampleResume);

        mockMvc.perform(get("/api/resumes/1/pdf"))
                .andExpect(header().string("Content-Disposition", containsString("attachment")));
    }

    // Test 8: JSON structure validation in GET
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestJSONResponseStructure() throws Exception {
        Mockito.when(resumeService.getAllResumes()).thenReturn(Arrays.asList(sampleResume));

        mockMvc.perform(get("/api/resumes"))
                .andExpect(jsonPath("$[0].skills").isArray())
                .andExpect(jsonPath("$[0].summary").value("Sample Summary"));
    }

    // Test 9: GET /api/resumes returns empty list
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestGetAllResumes_EmptyList() throws Exception {
        Mockito.when(resumeService.getAllResumes()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/resumes"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    // Test 10: POST with missing required fields
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestInvalidPostData() throws Exception {
        mockMvc.perform(post("/api/resumes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk()); // No validation yet
    }

    // Test 13: GET /api/resumes/{id}/pdf when not found
    @Test
    public void SpringBoot_DevelopCoreAPIsAndBusinessLogic_TestPDFGeneration_NotFound() throws Exception {
        Mockito.when(resumeService.getResume(123L)).thenReturn(null);

        mockMvc.perform(get("/api/resumes/123/pdf"))
                .andExpect(status().isNotFound());
    }
}
