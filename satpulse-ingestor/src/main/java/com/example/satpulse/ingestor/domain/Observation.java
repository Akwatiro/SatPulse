package com.example.satpulse.ingestor.domain;

import java.time.Instant;

public record Observation(
        long id,
        Instant start,
        Instant end,
        Long groundStationId,
        Integer noradCatalogId,
        String stationName,
        Long observationFrequency,
        String status) {
}