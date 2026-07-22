package com.pm.patientservice.kafka;

import com.pm.patientservice.model.Patient;
import com.pm.patientservice.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, byte[]> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(PatientService.class);

    public KafkaProducer(KafkaTemplate<String, byte[]> stringKafkaTemplate) {
        this.kafkaTemplate = stringKafkaTemplate;
    }

    public void sendEvent(Patient patient) {
        PatientEvent event = PatientEvent.newBuilder()
                .setPatientId(patient.getId().toString())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .setEventType("PATIENT_CREATED")
                .build();
        kafkaTemplate.send("patient", event.toByteArray())
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send event", ex);
                    } else {
                        log.info("Event sent successfully. Offset={}",
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
