package com.champsoft.vrms.modules.registration.api;

import com.champsoft.vrms.modules.registration.api.dto.RegistrationResponse;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class RegistrationRepresentationAssemblerTest {

    private final RegistrationRepresentationAssembler assembler = new RegistrationRepresentationAssembler();

    @Test
    void activeRegistrationIncludesWorkflowLinks() {
        var response = new RegistrationResponse(
                "reg-1",
                "veh-1",
                "own-1",
                "agt-1",
                "ABC123",
                LocalDate.of(2026, 12, 31),
                "ACTIVE"
        );

        var model = assembler.toModel(response);

        assertThat(model.getRequiredLink("self").getHref()).endsWith("/api/registrations/reg-1");
        assertThat(model.getRequiredLink("registrations").getHref()).endsWith("/api/registrations");
        assertThat(model.getRequiredLink("renew").getHref()).endsWith("/api/registrations/reg-1/renew");
        assertThat(model.getRequiredLink("cancel").getHref()).endsWith("/api/registrations/reg-1/cancel");
    }

    @Test
    void nonActiveRegistrationOmitsWorkflowLinks() {
        var response = new RegistrationResponse(
                "reg-2",
                "veh-1",
                "own-1",
                "agt-1",
                "ABC123",
                LocalDate.of(2026, 12, 31),
                "CANCELLED"
        );

        var model = assembler.toModel(response);

        assertThat(model.getRequiredLink("self").getHref()).endsWith("/api/registrations/reg-2");
        assertThat(model.getRequiredLink("registrations").getHref()).endsWith("/api/registrations");
        assertThat(model.getLinks("renew")).isEmpty();
        assertThat(model.getLinks("cancel")).isEmpty();
    }
}
