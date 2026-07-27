package com.example.mock1225.config;

import org.influxdb.InfluxDB;
import org.influxdb.InfluxDBFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InfluxConfig {

    @Bean
    public InfluxDB influxDB(
            @Value("${influx.url}") String url,
            @Value("${influx.database}") String database
    ) {
        InfluxDB influxDB = InfluxDBFactory.connect(url);
        influxDB.setDatabase(database);
        return influxDB;
    }
}


