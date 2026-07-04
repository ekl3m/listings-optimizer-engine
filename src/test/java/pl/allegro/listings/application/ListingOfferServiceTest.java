package pl.allegro.listings.application;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.allegro.listings.domain.ListingOffer;
import pl.allegro.listings.domain.ListingOfferRepository;
import pl.allegro.listings.domain.OfferStatus;
import pl.allegro.listings.domain.exception.ListingOfferNotFoundException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class ListingOfferServiceTest {

    @Mock
    private ListingOfferRepository repository;

    @InjectMocks
    private ListingOfferService offerService;

    @Test
    void shouldSuccessfullyActivateExistingOffer() {
        // Given
        UUID offerId = UUID.randomUUID();
        ListingOffer existingOffer = new ListingOffer(offerId, "Laptop Gamingowy", BigDecimal.valueOf(4500), OfferStatus.DRAFT);
        given(repository.findById(offerId)).willReturn(Optional.of(existingOffer));

        // When
        offerService.activateOffer(offerId);

        // Then
        ListingOffer expectedActivatedOffer = existingOffer.withStatus(OfferStatus.ACTIVE);
        then(repository).should().save(expectedActivatedOffer);
    }

    @Test
    void shouldThrowExceptionWhenActivatingNonExistingOffer() {
        // Given
        UUID offerId = UUID.randomUUID();
        given(repository.findById(offerId)).willReturn(Optional.empty());

        // When & Then
        assertThrows(ListingOfferNotFoundException.class, () -> offerService.activateOffer(offerId));
        then(repository).should(never()).save(any());
    }

    @Test
    void shouldSuccessfullyOptimizePriceWithinValidRange() {
        // Given
        UUID offerId = UUID.randomUUID();
        ListingOffer existingOffer = new ListingOffer(offerId, "Buty do biegania", BigDecimal.valueOf(300), OfferStatus.ACTIVE);
        given(repository.findById(offerId)).willReturn(Optional.of(existingOffer));

        // When
        offerService.optimizePrice(offerId, BigDecimal.valueOf(50));

        // Then
        ListingOffer expectedOptimizedOffer = existingOffer.withChangedPrice(BigDecimal.valueOf(250));
        then(repository).should().save(expectedOptimizedOffer);
    }
}