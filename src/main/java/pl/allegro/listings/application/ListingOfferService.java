package pl.allegro.listings.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.allegro.listings.domain.ListingOffer;
import pl.allegro.listings.domain.ListingOfferRepository;
import pl.allegro.listings.domain.OfferStatus;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ListingOfferService {

    private final ListingOfferRepository repository;

    public void activateOffer(UUID offerId) {
        log.info("Attempting to activate offer with ID: {}", offerId);

        repository.findById(offerId).ifPresentOrElse(
                offer -> {
                    ListingOffer activatedOffer = offer.withStatus(OfferStatus.ACTIVE);
                    repository.save(activatedOffer);
                    log.info("Offer [{}] successfully activated", offerId);
                },
                () -> log.warn("Activation failed. Offer [{}] not found", offerId)
        );
    }

    public void optimizePrice(UUID offerId, BigDecimal discountAmount) {
        log.debug("Starting price optimization for offer: {} with discount: {}", offerId, discountAmount);

        repository.findById(offerId).ifPresentOrElse(
                offer -> {
                    BigDecimal newPrice = offer.getPrice().subtract(discountAmount);
                    try {
                        ListingOffer optimizedOffer = offer.withChangedPrice(newPrice);
                        repository.save(optimizedOffer);
                        log.info("Offer [{}] optimized. New price: {}", offerId, newPrice);
                    } catch (IllegalArgumentException e) {
                        log.error("Failed to optimize price for offer [{}]: {}", offerId, e.getMessage());
                    }
                },
                () -> log.warn("Optimization failed. Offer [{}] not found", offerId)
        );
    }
}