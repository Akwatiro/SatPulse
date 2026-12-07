package com.example.satpulse.ingestor.adapters.outbound;

import com.example.satpulse.ingestor.application.port.out.ObservationSource;
import com.example.satpulse.ingestor.domain.Observation;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SatnogsApiClient implements ObservationSource {

    private static final String OBSERVATIONS_PATH = "/api/observations/";

    private final RestClient restClient;

    public SatnogsApiClient(
            RestClient.Builder restClientBuilder,
            @Value("${satnogs.api.base-url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    @Override
    public List<Observation> fetchFirstPage() {
        List<SatnogsObservationResponse> responses = restClient.get()
                .uri(OBSERVATIONS_PATH)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });

        if (responses == null) {
            throw new IllegalStateException("SatNOGS returned an empty response body");
        }

        return responses.stream()
                .map(this::toDomainObservation)
                .toList();
    }

    private Observation toDomainObservation(SatnogsObservationResponse response) {
        return new Observation(
                response.id(),
                response.start(),
                response.end(),
                response.groundStationId(),
                response.noradCatalogId(),
                response.stationName(),
                response.observationFrequency(),
                response.status());
    }
}