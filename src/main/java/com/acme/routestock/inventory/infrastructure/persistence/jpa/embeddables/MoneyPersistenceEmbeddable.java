package com.acme.routestock.inventory.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class MoneyPersistenceEmbeddable {

    @Column(name = "price_amount")
    private BigDecimal amount;

    @Column(name = "price_currency")
    private String currency;

    public MoneyPersistenceEmbeddable() {
    }

    public MoneyPersistenceEmbeddable(BigDecimal amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
