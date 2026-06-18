package com.acme.routestock.shared.infrastructure.persistence.jpa.configuration.strategy;

import io.github.encryptorcode.pluralize.Pluralize;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

/**
 * Hibernate physical naming strategy that converts entity and attribute names
 * to {@code snake_case} and pluralizes table names.
 *
 * <p>Example: an entity {@code StorePersistenceEntity} mapped without an explicit
 * table name resolves to table {@code stores}; an attribute {@code postalCode}
 * resolves to column {@code postal_code}.</p>
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    @Override
    public Identifier toPhysicalCatalogName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        if (name == null) return null;
        var snake = toSnakeCaseText(name.getText());
        var pluralized = Pluralize.plural(snake);
        return Identifier.toIdentifier(pluralized, name.isQuoted());
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    private Identifier toSnakeCase(Identifier identifier) {
        if (identifier == null) return null;
        var snake = toSnakeCaseText(identifier.getText());
        return Identifier.toIdentifier(snake, identifier.isQuoted());
    }

    private String toSnakeCaseText(String text) {
        if (text == null || text.isBlank()) return text;
        var regex = "([a-z])([A-Z])";
        var replacement = "$1_$2";
        return text.replaceAll(regex, replacement).toLowerCase(Locale.ROOT);
    }
}
