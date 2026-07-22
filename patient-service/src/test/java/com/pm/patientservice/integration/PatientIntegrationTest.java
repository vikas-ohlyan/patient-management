package com.pm.patientservice.integration;

import com.pm.patientservice.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.util.AssertionErrors.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PatientIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    PatientRepository repository;

    @Test
    void shouldCreatePatient() throws Exception {

        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                    {
                                        "name":"Vikas",
                                        "email":"vikas@gmail.com",
                                        "address":"Delhi",
                                        "dateOfBirth":"1995-01-01"
                                    }
                                """))
                .andExpect(status().isCreated());
        assertTrue("Patient should exist in the database after creation.", repository.existsByEmail("vikas@gmail.com"));

    }
}
