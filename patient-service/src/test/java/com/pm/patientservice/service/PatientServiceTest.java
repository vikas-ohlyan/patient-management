package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PatientServiceTest {
    @Mock
    private PatientRepository patientRepository;    //mockito creates fake PatientRepository

    @InjectMocks
    private PatientService patientService;  //mockito creates real PatientService & inject mocked repository object

    @Test
    void shouldCreatePatientSuccessfully() {
        PatientRequestDTO requestDTO = new PatientRequestDTO();
        requestDTO.setName("vikas");
        requestDTO.setAddress("sampla");
        requestDTO.setEmail("viaks@gmail.com");
        requestDTO.setDateOfBirth("1987-10-17");
        requestDTO.setRegisteredDate(String.valueOf(LocalDate.now()));

        Patient patient = PatientMapper.toModel(requestDTO);
        patient.setId(UUID.randomUUID());

        //mocking the behavior
        when(patientRepository.existsByEmail(requestDTO.getEmail())).thenReturn(false);
        when(patientRepository.save(any(Patient.class)))
                .thenReturn(patient);   //this does not call real save(), just returning the patient object created here only.

        PatientResponseDTO responseDTO = patientService.createPatient(requestDTO);  //now This does call the real createPatient() method, after going into real there are 2
                                                                                    //methods of repository called: existsByEmail() & save() and both behavior we already mocked
                                                                                    //here only. so their mocked version will be called.

        assertNotNull(responseDTO);
        assertEquals("vikas1", responseDTO.getName());

        verify(patientRepository).existsByEmail(responseDTO.getEmail());
        verify(patientRepository).save(any(Patient.class));

    }
}
