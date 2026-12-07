package com.example.satpulse.ingestor.adapters.outbound;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.example.satpulse.ingestor.domain.Observation;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.client.MockRestServiceServer;

@RestClientTest(SatnogsApiClient.class)
@TestPropertySource(properties = "satnogs.api.base-url=https://network.satnogs.org")
class SatnogsApiClientTest {

    @Autowired
    private SatnogsApiClient satnogsApiClient;

    @Autowired
    private MockRestServiceServer mockServer;

    @Test
    void fetchFirstPageMapsSatnogsResponseToDomainObservation() {
        mockServer.expect(requestTo("https://network.satnogs.org/api/observations/"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("""
                        [{
                          "id": 12345,
                          "start": "2026-12-01T10:00:00Z",
                          "end": "2026-12-01T10:05:00Z",
                          "ground_station": 456,
                          "norad_cat_id": 25544,
                          "station_name": "Demo Station",
                          "observation_frequency": 437800000,
                          "status": "good"
                        }]
                        """, MediaType.APPLICATION_JSON));

        List<Observation> observations = satnogsApiClient.fetchFirstPage();

        assertThat(observations).containsExactly(new Observation(
                12345,
                Instant.parse("2026-12-01T10:00:00Z"),
                Instant.parse("2026-12-01T10:05:00Z"),
                456L,
                25544,
                "Demo Station",
                437800000L,
                "good"));
        mockServer.verify();
    }
}