package pl.allegro.listings.domain;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public final class ListingOffer {

    private final UUID id;
    private final String title;
    private final BigDecimal price;
    private final OfferStatus status;

    public ListingOffer(UUID id, String title, BigDecimal price, OfferStatus status) {
        this.id = Objects.requireNonNull(id, "Id cannot be null");
        this.title = Objects.requireNonNull(title, "Title cannot be null");
        this.price = Objects.requireNonNull(price, "Price cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");

        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    public ListingOffer withChangedPrice(BigDecimal newPrice) {
        return new ListingOffer(this.id, this.title, newPrice, this.status);
    }

    public ListingOffer withStatus(OfferStatus newStatus) {
        return new ListingOffer(this.id, this.title, this.price, newStatus);
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public BigDecimal getPrice() { return price; }
    public OfferStatus getStatus() { return status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ListingOffer that = (ListingOffer) o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
