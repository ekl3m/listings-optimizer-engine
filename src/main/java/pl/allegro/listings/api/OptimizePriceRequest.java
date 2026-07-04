package pl.allegro.listings.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record OptimizePriceRequest(
        @NotNull(message = "Discount amount cannot be null")
        @DecimalMin(value = "0.01", message = "Discount must be greater than or equal to 0.01")
        BigDecimal discountAmount
) {}