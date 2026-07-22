package com.pm.patientservice.repository;

import com.pm.patientservice.model.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class PatientRepositoryTest {

    @Autowired
    private PatientRepository repository;

    @Test
    void shouldReturnTrueWhenEmailExists() {

        Patient patient = new Patient();
        patient.setId(UUID.randomUUID());
        patient.setName("Vikas");
        patient.setEmail("vikas@gmail.com");

        repository.save(patient);

        boolean exists =
                repository.existsByEmail("vikas@gmail.com");

        assertTrue(exists);
    }
}
