package org.spring.reservation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class PersonDto {

    private UUID id;
    @Schema(example = "Vovan", description = "Username", requiredMode = Schema.RequiredMode.REQUIRED)
    private String login;
}
