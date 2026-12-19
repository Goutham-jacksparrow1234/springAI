package com.goutham.openAI.config;

import io.opentelemetry.exporter.otlp.trace.OtlpGrpcSpanExporter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenTelimetryExperterConfig {

    @Bean
    public OtlpGrpcSpanExporter otlpGrpcSpanExporter(
            @Value("${opentelemetry.exporter.otlp.endpoint}") String url) {
        return OtlpGrpcSpanExporter.builder().setEndpoint(url).build();
    }
}
