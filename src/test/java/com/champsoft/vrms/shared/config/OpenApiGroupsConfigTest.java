package com.champsoft.vrms.shared.config;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OpenApiGroupsConfigTest {

    private final OpenApiGroupsConfig config = new OpenApiGroupsConfig();

    @Test
    void exposesAssignmentFiveSwaggerGroups() {
        assertThat(config.carsApi().getGroup()).isEqualTo("cars");
        assertThat(config.ownersApi().getGroup()).isEqualTo("owners");
        assertThat(config.agentsApi().getGroup()).isEqualTo("agents");
        assertThat(config.registrationApi().getGroup()).isEqualTo("registration");
    }
}
