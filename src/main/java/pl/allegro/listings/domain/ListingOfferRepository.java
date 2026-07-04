package pl.allegro.listings.domain;

import java.util.Optional;
import java.util.UUID;

public interface ListingOfferRepository {
    void save(ListingOffer offer);
    Optional<ListingOffer> findById(UUID id);
}
