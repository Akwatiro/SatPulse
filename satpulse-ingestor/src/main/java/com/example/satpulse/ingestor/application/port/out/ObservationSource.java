package com.example.satpulse.ingestor.application.port.out;

import com.example.satpulse.ingestor.domain.Observation;
import java.util.List;

public interface ObservationSource {

    List<Observation> fetchFirstPage();
}