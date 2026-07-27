package com.example.mock1225.service;

import org.influxdb.InfluxDB;
import org.influxdb.dto.Point;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class InfluxMetricsService {

    private final InfluxDB influxDB;

    public InfluxMetricsService(InfluxDB influxDB) {
        this.influxDB = influxDB;
    }

    public void writeIncomingRequest(String price, String message_id, long timestampMs, String endpoint, int statusCode,
                                     long responseTimeMs) {
        Point point = Point.measurement("incoming_requests")
                .time(timestampMs, TimeUnit.MILLISECONDS)
                .tag("endpoint", endpoint)
                .addField("price", price)
                .addField("message_id", message_id)
                .tag("status_code", String.valueOf(statusCode))
                .addField("response_time_ms", responseTimeMs)

                .build();

        influxDB.write(point);
    }
}
