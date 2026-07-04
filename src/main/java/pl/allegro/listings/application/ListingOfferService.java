package pl.allegro.listings.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.allegro.listings.domain.ListingOffer;
import pl.allegro.listings.domain.ListingOfferRepository;
import pl.allegro.listings.domain.OfferStatus;
import pl.allegro.listings.domain.exception.ListingOfferNotFoundException;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ListingOfferService {

    private final ListingOfferRepository repository;

    public void activateOffer(UUID offerId) {
        log.info("Attempting to activate offer with ID: {}", offerId);

        ListingOffer offer = repository.findById(offerId)
                .orElseThrow(() -> new ListingOfferNotFoundException("Offer with ID [" + offerId + "] not found"));

        ListingOffer activatedOffer = offer.withStatus(OfferStatus.ACTIVE);
        repository.save(activatedOffer);
        log.info("Offer [{}] successfully activated", offerId);
    }

    public void optimizePrice(UUID offerId, BigDecimal discountAmount) {
        log.debug("Starting price optimization for offer: {} with discount: {}", offerId, discountAmount);

        ListingOffer offer = repository.findById(offerId)
                .orElseThrow(() -> new ListingOfferNotFoundException("Offer with ID [" + offerId + "] not found"));

        BigDecimal newPrice = offer.getPrice().subtract(discountAmount);
        ListingOffer optimizedOffer = offer.withChangedPrice(newPrice);
        repository.save(optimizedOffer);
        log.info("Offer [{}] optimized. New price: {}", offerId, newPrice);
    }
}