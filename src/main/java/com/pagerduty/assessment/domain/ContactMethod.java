package com.pagerduty.assessment.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ContactMethod(String id, String type, String summary, String self, String html_url) {
}
