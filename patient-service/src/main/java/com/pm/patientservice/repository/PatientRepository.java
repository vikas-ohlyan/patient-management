package com.pm.patientservice.repository;

import com.pm.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    //at run time spring will generate query on the basis of these method's names
    //basically spring data jpa parses the method name to generate query, so there is a specific
    //pattern to name the methods which is: <prefix>By<field1>And<field2><operator>
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, UUID id);
}
