package ro.uvt.info.dw.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.info.dw.cassandra.AssetsRepository;
import ro.uvt.info.dw.cassandra.models.Asset;
import ro.uvt.info.dw.services.IngestService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/api/ingest", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class IngestController {
    private final AssetsRepository assetsRepository;
    private final IngestService ingestService;

    /**
     * Usage example
     *  curl "http://localhost:8080/api/ingest"
     *
     * @return a list of all available asset ids
     */
    @GetMapping
    public Iterable<Asset> ingest(String symbol) {

        //symbols.forEach(ingestService::loadDataForSymbol);
        ingestService.loadDataForSymbol(symbol);

        return assetsRepository.findAll();
    }
}
