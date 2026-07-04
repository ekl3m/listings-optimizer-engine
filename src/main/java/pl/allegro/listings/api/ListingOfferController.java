package pl.allegro.listings.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.allegro.listings.application.ListingOfferService;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/v1/offers")
@RequiredArgsConstructor
public class ListingOfferController {

    private final ListingOfferService offerService;

    @PostMapping("/{id}/activation")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void activateOffer(@PathVariable UUID id) {
        log.info("REST request to activate offer: {}", id);
        offerService.activateOffer(id);
    }

    @PatchMapping("/{id}/price-optimization")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void optimizePrice(
            @PathVariable UUID id,
            @Valid @RequestBody OptimizePriceRequest request
    ) {
        log.info("REST request to optimize price for offer: {} with discount: {}", id, request.discountAmount());
        offerService.optimizePrice(id, request.discountAmount());
    }
}