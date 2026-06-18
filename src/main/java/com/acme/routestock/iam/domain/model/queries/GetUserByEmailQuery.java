package com.acme.routestock.iam.domain.model.queries;

import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;

public record GetUserByEmailQuery(EmailAddress emailAddress) {
}
