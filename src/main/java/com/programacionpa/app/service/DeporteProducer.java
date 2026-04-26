package com.programacionpa.app.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.programacionpa.app.config.RabbitConfig;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class DeporteProducer {

    private final RabbitTemplate rabbitTemplate;
    private int count = 1;

    private final List<String> countries = Arrays.asList("es", "fr", "usa");
    private final List<String> sports = Arrays.asList("futbol", "tenis", "voleibol");
    private final List<String> eventTypes = Arrays.asList("envivo", "noticia");

    public DeporteProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Se ejecuta cada segundo automáticamente
    @Scheduled(fixedRate = 1000)
    public void enviarEvento() {
        Collections.shuffle(countries);
        Collections.shuffle(sports);
        Collections.shuffle(eventTypes);

        String routingKey = String.format("%s.%s.%s", countries.get(0), sports.get(0), eventTypes.get(0));
        String message = "Evento " + count;

        //System.out.println("Enviando a " + routingKey + ": " + message);
        
        // Spring se encarga de la conexión y el canal
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, routingKey, message);
        count++;
    }
}
