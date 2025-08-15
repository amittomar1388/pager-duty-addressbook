package com.pagerduty.assessment.domain;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record User (String id, String name, String email, @JsonAlias("contact_methods") List<ContactMethod>  contactMethods){
}
