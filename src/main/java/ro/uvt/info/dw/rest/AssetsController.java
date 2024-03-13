package ro.uvt.info.dw.rest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.info.dw.cassandra.AssetsRepository;
import ro.uvt.info.dw.cassandra.models.Asset;

@RestController
@RequestMapping(path = "/api/assets", produces = MediaType.APPLICATION_JSON_VALUE)
public record AssetsController(AssetsRepository assetsRepository) {

    /**
     * Usage example
     *  curl "http://localhost:8080/api/assets"
     *
     * @return a list of all available asset ids
     */
    @GetMapping
    public Iterable<String> getAllAssetIds( ) {
        var assetIds = assetsRepository.findAll().stream().map(Asset::getId);

        return assetIds.toList();
    }
}
