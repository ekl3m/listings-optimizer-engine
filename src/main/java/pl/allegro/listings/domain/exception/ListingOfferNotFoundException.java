package pl.allegro.listings.domain.exception;

public class ListingOfferNotFoundException extends RuntimeException {
    public ListingOfferNotFoundException(String message) {
        super(message);
    }
}