package com.diliveryboy.service;

import com.diliveryboy.config.AppConstants;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class kafkaservice {
    @Autowired
     private KafkaTemplate<String, String> kafkatemplate;
//    @Autowired
//    private Logger logger = (Logger) LoggerFactory.getLogger(kafkaservice.class);
    public Boolean updatelocation(String location){

            this.kafkatemplate.send(AppConstants.LOCATION_TOPIC_NAME, location);
//        this.logger.info("message produced");


        return true;
    }
}
