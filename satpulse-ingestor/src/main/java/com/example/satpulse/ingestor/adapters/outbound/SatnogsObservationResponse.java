package com.example.satpulse.ingestor.adapters.outbound;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

public record SatnogsObservationResponse(
        long id,
        Instant start,
        Instant end,
        @JsonProperty("ground_station") Long groundStationId,
        @JsonProperty("norad_cat_id") Integer noradCatalogId,
        @JsonProperty("station_name") String stationName,
        @JsonProperty("observation_frequency") Long observationFrequency,
        String status) {
}