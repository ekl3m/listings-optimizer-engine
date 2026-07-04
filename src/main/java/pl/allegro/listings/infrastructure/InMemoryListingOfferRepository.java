package pl.allegro.listings.infrastructure;

import org.springframework.stereotype.Repository;
import pl.allegro.listings.domain.ListingOffer;
import pl.allegro.listings.domain.ListingOfferRepository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
class InMemoryListingOfferRepository implements ListingOfferRepository {

    private final Map<UUID, ListingOffer> storage = new ConcurrentHashMap<>();

    @Override
    public void save(ListingOffer offer) {
        storage.put(offer.getId(), offer);
    }

    @Override
    public Optional<ListingOffer> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }
}