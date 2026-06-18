package com.acme.routestock.commerce.domain.model.aggregates;

import com.acme.routestock.commerce.domain.model.commands.RegisterStoreCommand;
import com.acme.routestock.commerce.domain.model.events.StoreRegisteredEvent;
import com.acme.routestock.commerce.domain.model.valueobjects.Location;
import com.acme.routestock.commerce.domain.model.valueobjects.MerchantId;
import com.acme.routestock.commerce.domain.model.valueobjects.Rating;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

/**
 * Store aggregate root.
 *
 * <p>Represents a bodega, comercio local or vendedor ambulante registered in
 * RouteStock by a merchant. Holds its location and aggregated rating.</p>
 */
@Getter
public class Store extends AbstractDomainAggregateRoot<Store> {

    @Setter
    private Long id;

    private MerchantId merchantId;
    private String name;
    private StoreType storeType;
    private Location location;
    private Rating rating;

    public Store(Long id, MerchantId merchantId, String name, StoreType storeType, Location location, Rating rating) {
        this.id = id;
        this.merchantId = Objects.requireNonNull(merchantId, "merchantId must not be null");
        this.name = requireName(name);
        this.storeType = Objects.requireNonNull(storeType, "storeType must not be null");
        this.location = Objects.requireNonNull(location, "location must not be null");
        this.rating = rating == null ? Rating.empty() : rating;
    }

    public Store(MerchantId merchantId, String name, StoreType storeType, Location location) {
        this(null, merchantId, name, storeType, location, Rating.empty());
    }

    public Store(RegisterStoreCommand command) {
        this(new MerchantId(command.merchantId()),
                command.name(),
                command.storeType(),
                new Location(command.latitude(), command.longitude(), command.address()));
    }

    public Store updateInformation(String name, Location location) {
        this.name = requireName(name);
        this.location = Objects.requireNonNull(location, "location must not be null");
        return this;
    }

    public Store addRatingScore(int score) {
        this.rating = this.rating.addScore(score);
        return this;
    }

    public void onRegistered() { registerDomainEvent(StoreRegisteredEvent.from(this)); }

    private static String requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Store name must not be null or blank");
        }
        return name;
    }
}
