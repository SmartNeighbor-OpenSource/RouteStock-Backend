package com.acme.routestock.inventory.domain.model.aggregates;

import com.acme.routestock.inventory.domain.model.commands.AddProductToInventoryCommand;
import com.acme.routestock.inventory.domain.model.events.ProductAddedToInventoryEvent;
import com.acme.routestock.inventory.domain.model.valueobjects.Availability;
import com.acme.routestock.inventory.domain.model.valueobjects.Money;
import com.acme.routestock.inventory.domain.model.valueobjects.StoreId;
import com.acme.routestock.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Product aggregate root.
 *
 * <p>Represents an article registered within the inventory (Inventario) of a store.
 * Holds its price, stock and availability, and is visible/searchable by consumers.</p>
 */
@Getter
public class Product extends AbstractDomainAggregateRoot<Product> {

    @Setter
    private Long id;

    private StoreId storeId;
    private String name;
    private String description;
    private Money price;
    private int stock;
    private Availability availability;

    public Product(Long id, StoreId storeId, String name, String description, Money price, int stock, Availability availability) {
        this.id = id;
        this.storeId = Objects.requireNonNull(storeId, "storeId must not be null");
        this.name = requireName(name);
        this.description = description == null ? "" : description;
        this.price = Objects.requireNonNull(price, "price must not be null");
        this.stock = requireStock(stock);
        this.availability = availability == null ? resolveAvailability(stock) : availability;
    }

    public Product(StoreId storeId, String name, String description, Money price, int stock) {
        this(null, storeId, name, description, price, stock, resolveAvailability(stock));
    }

    public Product(AddProductToInventoryCommand command) {
        this(new StoreId(command.storeId()),
                command.name(),
                command.description(),
                new Money(command.price(), command.currency() == null ? "PEN" : command.currency()),
                command.stock());
    }

    public Product updatePrice(BigDecimal amount, String currency) {
        this.price = new Money(amount, currency == null ? this.price.currency() : currency);
        return this;
    }

    public Product updateStock(int stock) {
        this.stock = requireStock(stock);
        this.availability = resolveAvailability(stock);
        return this;
    }

    public void onAddedToInventory() { registerDomainEvent(ProductAddedToInventoryEvent.from(this)); }

    public boolean isAvailable() { return availability == Availability.AVAILABLE; }

    private static Availability resolveAvailability(int stock) {
        return stock > 0 ? Availability.AVAILABLE : Availability.OUT_OF_STOCK;
    }

    private static String requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be null or blank");
        }
        return name;
    }

    private static int requireStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock must not be negative");
        }
        return stock;
    }

    public Product updateDetails(String name, String description, BigDecimal amount, String currency, int stock) {
        this.name = requireName(name);
        this.description = description == null ? "" : description;
        this.price = new Money(amount, currency == null ? this.price.currency() : currency);
        this.stock = requireStock(stock);
        this.availability = resolveAvailability(stock);
        return this;
    }
}
