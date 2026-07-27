package com.example.mock1225.controller;

import com.example.mock1225.model.RequestDTO;
import com.example.mock1225.model.ResponseDTO;
import com.example.mock1225.service.InfluxMetricsService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);
    ObjectMapper mapper = new ObjectMapper();
    private AtomicLong delay = new AtomicLong(0);
    private InfluxMetricsService influxMetricsService;

    public MainController(InfluxMetricsService influxMetricsService) {
        this.influxMetricsService = influxMetricsService;
    }

    @PostMapping(
            value = "/buy",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseDTO buy(@RequestBody RequestDTO requestDTO,
                           HttpServletRequest httpRequest) {
        long start = System.currentTimeMillis();
        long d = delay.get();
        if (d > 0) {
            try {
                Thread.sleep(d);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        long timestamp = System.currentTimeMillis();
        String message_id = UUID.randomUUID().toString();
        String price = requestDTO.getPrice();
        String method = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();

        ResponseDTO responseDTO = new ResponseDTO(
                price,
                message_id,
                String.valueOf(timestamp),
                method,
                uri
        );
        long end = System.currentTimeMillis();
        long responseTimeMs = end - start;

        log.info("*** RequestDTO ***" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
        log.info("*** ResponseDTO ***" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

        influxMetricsService.writeIncomingRequest(
                price,
                message_id,
                timestamp,
                uri,
                200,
                responseTimeMs
        );

        return responseDTO;
    }

    @PostMapping("/set_delay")
    public long setDelay(@RequestBody String body) {
        long new_delay = Long.parseLong(body);
        delay.set(new_delay);

        log.info("SET_DELAY applied: {} ms", new_delay);

        return new_delay;
    }
}


