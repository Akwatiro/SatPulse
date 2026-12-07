package com.example.satpulse.ingestor.adapters.inbound;

import com.example.satpulse.ingestor.application.FetchSatnogsObservationsUseCase;
import com.example.satpulse.ingestor.domain.Observation;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/satnogs/observations")
public class ObservationController {

    private final FetchSatnogsObservationsUseCase fetchSatnogsObservations;

    public ObservationController(FetchSatnogsObservationsUseCase fetchSatnogsObservations) {
        this.fetchSatnogsObservations = fetchSatnogsObservations;
    }

    @GetMapping
    public List<Observation> fetchFirstPage() {
        return fetchSatnogsObservations.execute();
    }
}