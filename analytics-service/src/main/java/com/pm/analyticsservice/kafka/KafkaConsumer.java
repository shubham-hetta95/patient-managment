package com.pm.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);


    @jakarta.annotation.PostConstruct
    public void init() {
        log.info("Kafka Consumer Bean Initialized and ready to listen...");
    }

    @KafkaListener(topics = "patient", groupId = "#{T(java.util.UUID).randomUUID().toString()}")
    public void consumerEvent(byte[] event){
        try {
            log.info("Inside Kafka Consumer");
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            // ..perform any business related to analytics service here

            log.info("Received Patient Event: [PatientId={},PatientName={},PatientEmail={}]",
                    patientEvent.getPatientId(),
                    patientEvent.getName(),
                    patientEvent.getEmail());
        }catch (InvalidProtocolBufferException e){
            log.error("Error deserializing event {}", e.getMessage());
        }
    }
}
