package ro.uvt.info.dw.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.info.dw.mongo.MngAssetsRepository;
import ro.uvt.info.dw.mongo.models.Asset;

@RestController
@RequestMapping(path = "/api/mongo-assets", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class MngAssetsController {
    private final MngAssetsRepository assetsRepository;

    /**
     * Usage example
     *  curl "http://localhost:8080/api/mongo-assets"
     *
     * @return a list of all available asset ids
     */
    @GetMapping
    public Iterable<Asset> getAllAssetIds( ) {
        return assetsRepository.findAll();
    }
}
