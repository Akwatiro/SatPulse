package com.example.satpulse.ingestor.application;

import com.example.satpulse.ingestor.application.port.out.ObservationSource;
import com.example.satpulse.ingestor.domain.Observation;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FetchSatnogsObservationsUseCase {

    private final ObservationSource observationSource;

    public FetchSatnogsObservationsUseCase(ObservationSource observationSource) {
        this.observationSource = observationSource;
    }

    public List<Observation> execute() {
        return observationSource.fetchFirstPage();
    }
}