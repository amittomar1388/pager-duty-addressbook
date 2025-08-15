package com.pagerduty.assessment.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties
public record UserResponse(int offset, int limit, boolean more, int total, User[] users) {
}
