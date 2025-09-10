package com.diliveryboy.controller;

import com.diliveryboy.service.kafkaservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.streams.KafkaStreamsInteractiveQueryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RequestMapping("/location")
@RestController
public class locationController {

    @Autowired
    private kafkaservice kafkaservice;
    @PostMapping("/update")
    public ResponseEntity<?> updateloctaion(){

        for (int i=0;i<=1000000;i++) {
            this.kafkaservice.updatelocation("(" + Math.round(Math.random() * 100) + "," + Math.round(Math.random() * 100) + ")");

        }
            return new ResponseEntity<>(Map.of("message", "LocationUpdated"), HttpStatus.OK);

    }
}
